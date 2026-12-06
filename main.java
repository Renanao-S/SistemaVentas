import java.sql.SQLException;

import javax.swing.JFrame;

import conexion.ConexionBD;
import vistas.VistaLogin;

public class main{
    public static void main(String[] args){
        //Vista para iniciar sesión
        VistaLogin vistaLogin =  new VistaLogin();
        vistaLogin.setVisible(true);

         try {
        ConexionBD.conectar();
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
    }
    }   
}