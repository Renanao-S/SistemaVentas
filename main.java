import java.sql.SQLException;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import conexion.ConexionBD;
import vistas.VistaAdmin;
import vistas.VistaLogin;
import vistas.VistaPublico;

public class main{
    public static void main(String[] args){
    
    VistaAdmin vistaAdmin = new VistaAdmin();
    vistaAdmin.setVisible(true);
    //SwingUtilities.invokeLater(() -> {
        //VistaPublico vista = new VistaPublico();
        //vista.setVisible(true);
    //});
    }   
}