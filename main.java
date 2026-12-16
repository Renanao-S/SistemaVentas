import javax.swing.SwingUtilities;

import vistas.VistaAdmin;
import vistas.VistaLogin;
import vistas.VistaPublico;
import vistas.VistaVendedor;

public class main{
    public static void main(String[] args){
        VistaVendedor vistaVendedor = new VistaVendedor();
        vistaVendedor.setVisible(true);
    //SwingUtilities.invokeLater(() -> {
        //VistaPublico vista = new VistaPublico();
        //vista.setVisible(true);
    //});
    }   
}