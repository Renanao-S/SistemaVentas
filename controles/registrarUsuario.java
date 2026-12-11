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
    public boolean listarUsuario(){
        String sql = "SELECT Rut, Nombre, Apellido, Correo, Rol, Estado FROM usuarios";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement statement = conexion.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()) {
            
            ArrayList<Usuario> usuarios = new ArrayList<>();
            while (resultSet.next()) {
                String rut = resultSet.getString("rut");
                String nombre = resultSet.getString("nombre");
                String apellido = resultSet.getString("apellido");
                String correo = resultSet.getString("correo");
                String rol = resultSet.getString("rol");
                String estado = resultSet.getString("estado");
            }
            // Aquí puedes hacer algo con la lista de usuarios, como imprimirlos o retornarlos
            return true;
        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
            return false;
        }
    }
}