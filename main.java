import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import conexion.ConexionBD;
import vistas.VistaLogin;
import vistas.VistaPublico;

public class main{
    public static void main(String[] args){
        VistaLogin vistaLogin =  new VistaLogin();
        vistaLogin.setVisible(false);

    SwingUtilities.invokeLater(() -> {
        VistaPublico vista = new VistaPublico();
        vista.setVisible(true);
    });
    }   
}