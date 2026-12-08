package vistas;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class VistaAdmin extends JFrame {
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(255, 249, 239);
    private final Color TERRACOTA = new Color(174, 97, 87);
    public VistaAdmin(){
        setTitle("Administrador");
        setSize(1200, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        //Creación de pestañas
        JTabbedPane pestañas = new JTabbedPane();
        pestañas.setBounds(0, 0, 1200, 750);
        pestañas.setBackground(TERRACOTA);
        pestañas.setForeground(Color.WHITE);
        add(pestañas);

        //Panel de Usuarios
        JPanel panelUsuarios = new JPanel();
        panelUsuarios.setBackground(CREMA);

        //Panel de productos
        JPanel panelProductos = new JPanel();
        panelProductos.setBackground(CREMA);

        //Panel Dashboard
        JPanel panelDashboard = new JPanel();
        panelDashboard.setBackground(CREMA);

        pestañas.addTab("Usuarios", panelUsuarios);
        pestañas.addTab("Productos", panelProductos);
        pestañas.addTab("Dashboard", panelDashboard);
    }
    
}
