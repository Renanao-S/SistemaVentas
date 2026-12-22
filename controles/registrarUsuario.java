package controles;
import modelo.Usuario;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import org.mindrot.jbcrypt.BCrypt;

public class registrarUsuario {
    
    public boolean guardarUsuario(Usuario usuario){
           String sql = "INSERT INTO usuarios (rut, nombre, apellido, correo, contrasena_hash, rol, estado)" +
           "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement statement = conexion.prepareStatement(sql)) {
            statement.setString(1, usuario.getRut()); // rut
            statement.setString(2, usuario.getNombre()); // nombre
            statement.setString(3, usuario.getApellido()); // apellido
            statement.setString(4, usuario.getCorreo()); // correo
            statement.setString(5, usuario.getContraseña()); // contrasena_hash
            statement.setString(6, usuario.getRol()); // rol
            statement.setString(7, usuario.getEstado().toString()); // estado

            return statement.executeUpdate() > 0;
        }catch (SQLException e) {
            System.out.println("Error al guardar usuario: " + e.getMessage());
            return false;
        }
    }
    public ArrayList<Usuario> listarUsuario(){
        String sql = "SELECT * FROM usuarios ORDER BY id_usuario DESC";
        ArrayList<Usuario> usuarios = new ArrayList<>();
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement statement = conexion.prepareStatement(sql);
            ResultSet resultado = statement.executeQuery()) {
            
            while (resultado.next()) {
                Usuario usuario = new Usuario(
                    resultado.getString("rut"),
                    resultado.getString("nombre"),
                    resultado.getString("apellido"),
                    resultado.getString("correo"),
                    resultado.getString("contrasena_hash"),
                    resultado.getString("rol"),
                    resultado.getString("estado"),
                    resultado.getBoolean("cambio_contrasena")
                );
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }
        return usuarios;
    }

    public boolean eliminarUsuario(String rut){
        String sql = "DELETE FROM usuarios WHERE rut = ?";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                sentencia.setString(1, rut);
                return sentencia.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println("El usuario no se pudo eliminar" + e.getMessage());
            return false;
        }
    }

    public boolean modificarUsuario(String rutAnterior, Usuario usuario){
        String sql = "UPDATE usuarios SET rut = ?, nombre = ?, " 
                       + "apellido = ?, correo = ?," 
                       + "rol = ?, estado = ? WHERE rut = ?";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                sentencia.setString(1,usuario.getRut());
                sentencia.setString(2,usuario.getNombre());
                sentencia.setString(3, usuario.getApellido());
                sentencia.setString(4, usuario.getCorreo());
                sentencia.setString(5, usuario.getRol());
                sentencia.setString(6,usuario.getEstado());
                sentencia.setString(7, rutAnterior);
                return sentencia.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println("EL usuario no se ha podido modificar" + e.getMessage());
            return false;
        }
    }
    public ArrayList<Usuario> buscarUsuario(String codigo){
        ArrayList<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE rut = ? or nombre LIKE ?";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                sentencia.setString(1, codigo);
                sentencia.setString(2, "%" + codigo + "%");

                ResultSet resultado = sentencia.executeQuery();
                while(resultado.next()){
                    Usuario usuario = new Usuario(
                        resultado.getString("rut"),
                        resultado.getString("nombre"),
                        resultado.getString("apellido"),
                        resultado.getString("correo"),
                        resultado.getString("contrasena_hash"),
                        resultado.getString("rol"),
                        resultado.getString("estado"),
                        resultado.getBoolean("cambio_contrasena")
                    );
                    usuarios.add(usuario);
                } 
                return usuarios;                 
            }catch(SQLException e){
                System.out.println("Error al buscar el usuario " + e.getMessage());
            }
            return usuarios;
    }
    public Usuario iniciarUsuario(String correo, String contrasenaIngresada){
        String sql = "SELECT * FROM usuarios WHERE correo = ? and estado = 'ACTIVO' ";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                sentencia.setString(1, correo);
                ResultSet rs = sentencia.executeQuery();
                if(rs.next()){
                    String hashGuardado = rs.getString("contrasena_hash");
                    if(Encriptar.verificar(contrasenaIngresada, hashGuardado)){
                        String rol = rs.getString("rol");
                        if(rol.equals("VENDEDOR") || rol.equals("ADMINISTRADOR")){
                            Usuario usuario = new Usuario(
                                rs.getString("rut"),
                                rs.getString("nombre"),
                                rs.getString("apellido"),
                                rs.getString("correo"),
                                hashGuardado,
                                rol,
                                rs.getString("estado"),
                                rs.getBoolean("cambio_contrasena")
                            );
                            return usuario;
                        }
                    }
                }
            }catch(SQLException e){
                System.out.println("No se pudo encontrar al usuario" + e.getMessage());
            }
            return null;
    }
    public boolean cambiarContraseña(String contraseña_nueva, Usuario usuario){
        String sql = "UPDATE usuarios SET contrasena_hash = ?, cambio_contrasena = TRUE WHERE rut = ?";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                String hash = BCrypt.hashpw(contraseña_nueva, BCrypt.gensalt());
                sentencia.setString(1, hash);
                sentencia.setString(2, usuario.getRut());
                return sentencia.executeUpdate() > 0;
            }catch(SQLException e){
                System.out.print("No se ha podido modificar la contraseña" + " " + e.getMessage());
                return false;
            }
    }
}