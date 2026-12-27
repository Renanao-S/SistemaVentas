import javax.swing.SwingUtilities;

import vistas.MetodoPago;
import vistas.VistaPublico;
import vistas.VistaVendedor;

public class main{
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            VistaPublico vista = new VistaPublico();
            vista.setVisible(true);
        });
    }   
}