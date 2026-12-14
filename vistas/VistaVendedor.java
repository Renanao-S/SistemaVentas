package vistas;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.*;
import java.awt.*;

public class VistaVendedor extends JFrame{
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);
    public VistaVendedor(){
        setTitle("Panel de ventas");
        setSize(1200, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        JPanel panelVendedor = new JPanel();
        panelVendedor.setBackground(CREMA);
        add(panelVendedor);
    }
}
