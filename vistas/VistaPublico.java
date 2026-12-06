
package vistas;

import javax.swing.*;
import java.awt.*;

public class VistaPublico extends JFrame {

    // Colores de Sweet Moment
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);

    public VistaPublico() {

        setTitle("Sweet Moment");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel principal
        JPanel principal = new JPanel(new BorderLayout());
        principal.setBackground(CREMA);

        // Agregamos las secciones
        principal.add(crearEncabezado(), BorderLayout.NORTH);
        principal.add(crearContenido(), BorderLayout.CENTER);

        add(principal);
    }

    private JPanel crearEncabezado() {
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setBackground(CAFE);
        encabezado.setBorder(
            BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        JLabel nombre = new JLabel("Sweet Moment");
        nombre.setForeground(CREMA);
        nombre.setFont(new Font("Serif", Font.BOLD, 30));

        JPanel navegacion = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 15, 5)
        );
        navegacion.setBackground(CAFE);

        String[] opciones = {
            "Cafés", "Postres", "Menú", "Promociones","Iniciar Sesión"
        };

        for (String opcion : opciones) {
            JButton boton = new JButton(opcion);
            boton.setForeground(CREMA);
            boton.setBackground(CAFE);
            boton.setBorderPainted(false);
            boton.setFocusPainted(false);
            boton.setFont(new Font("Arial", Font.PLAIN, 14));

        }
        

        encabezado.add(nombre, BorderLayout.WEST);
        encabezado.add(navegacion, BorderLayout.EAST);

        return encabezado;
    }

   private JPanel crearContenido() {

    JPanel contenido = new JPanel(new BorderLayout());
    contenido.setBackground(CREMA);

    JLabel titulo = new JLabel("Nuestro menú");
    titulo.setFont(new Font("Serif", Font.BOLD, 32));
    titulo.setForeground(CAFE);

    titulo.setBorder(
        BorderFactory.createEmptyBorder(25, 30, 15, 30)
    );

    JPanel productos = crearPanelProductos();

    JScrollPane desplazamiento = new JScrollPane(productos);
    desplazamiento.setBorder(null);
    desplazamiento.getVerticalScrollBar().setUnitIncrement(16);

    contenido.add(titulo, BorderLayout.NORTH);
    contenido.add(desplazamiento, BorderLayout.CENTER);

    return contenido;
}
private JPanel crearPanelProductos() {

    JPanel panel = new JPanel(new GridLayout(0, 3, 20, 20));
    panel.setBackground(CREMA);

    panel.setBorder(
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    );

    // Productos de prueba
    panel.add(new TarjetaProducto("Capuccino", "$2.500"));
    panel.add(new TarjetaProducto("Torta de chocolate", "$3.500"));
    panel.add(new TarjetaProducto("Croissant", "$1.800"));
    panel.add(new TarjetaProducto("Latte frío", "$2.800"));
    panel.add(new TarjetaProducto("Cheesecake", "$3.200"));
    panel.add(new TarjetaProducto("Mocaccino", "$2.900"));

    return panel;
}
}
