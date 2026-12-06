package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Datos necesarios para conectarse a la base de datos MySQL.
    private static final String URL =
            "jdbc:mysql://localhost:3306/sweet_moment_pos";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";

    public static Connection conectar() throws SQLException {
        try {
            // Carga el conector MySQL que debe estar en la carpeta lib.
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Conexión con éxito");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "No se encontro el conector MySQL en la carpeta lib", e);
        }

        // Abre y retorna la conexion con la base de datos.
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
