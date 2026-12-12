package controles;
import modelo.Usuario;
import conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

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
        String sql = "SELECT * FROM usuarios";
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
                    resultado.getString("estado")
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
            System.out.println("El usuario no se pudo eliminar");
            return false;
        }
    }
}