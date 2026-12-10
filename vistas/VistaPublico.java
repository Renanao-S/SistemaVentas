
package vistas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import modelo.Producto;

public class VistaPublico extends JFrame {

    // Colores de Sweet Moment
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);
    private ArrayList<Producto> listaProductos = new ArrayList<>();
    private JPanel panelProductos;

    public VistaPublico() {

        setTitle("Sweet Moment");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cargarProductosPrueba();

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

            //Botón para iniciar Sesión
            JButton btnIniciarSesion = new JButton("Iniciar Sesion");
            btnIniciarSesion.setForeground(CREMA);
            btnIniciarSesion.setBackground(CAFE);
            btnIniciarSesion.setBorderPainted(false);
            btnIniciarSesion.setFocusPainted(false);
            btnIniciarSesion.setFont(new Font("Arial", Font.PLAIN, 14));

            navegacion.add(btnIniciarSesion);
            
            btnIniciarSesion.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
                VistaLogin vistaLogin = new VistaLogin();
                vistaLogin.setVisible(true);
            }
        });
        

        encabezado.add(nombre, BorderLayout.WEST);
        encabezado.add(navegacion, BorderLayout.EAST);

        return encabezado;

    }
    private void filtrarProductos(String categoria) {

    // Limpiamos las tarjetas anteriores
    panelProductos.removeAll();

    // Recorremos nuestra lista de productos
    for (Producto producto : listaProductos) {

        // Comprobamos si pertenece a la categoría seleccionada
        if (categoria.equals("Todos") ||
            producto.getCategoria().equals(categoria)) {

            panelProductos.add(
                new TarjetaProducto(
                    producto.getNombre(),
                    producto.getPrecio()
                )
            );
        }
    }

    // Actualizamos visualmente el panel
    panelProductos.revalidate();
    panelProductos.repaint();
}

   
private JPanel crearContenido() {

    JPanel contenido = new JPanel(new BorderLayout());
    contenido.setBackground(CREMA);

    // Panel superior: título y categorías
    JPanel superior = new JPanel();
    superior.setLayout(new BoxLayout(superior, BoxLayout.Y_AXIS));
    superior.setBackground(CREMA);

    JLabel titulo = new JLabel("Nuestro menú");
    titulo.setFont(new Font("Serif", Font.BOLD, 32));
    titulo.setForeground(CAFE);
    titulo.setBorder(
        BorderFactory.createEmptyBorder(25, 30, 15, 30)
    );

    JPanel categorias = new JPanel(
        new FlowLayout(FlowLayout.LEFT, 15, 5)
    );
    categorias.setBackground(CREMA);

    String[] opciones = {"Todos", "Cafés", "Postres", "Otros"};

    for (String opcion : opciones) {

        JButton boton = new JButton(opcion);

        boton.setBackground(TERRACOTA);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);

        boton.addActionListener(e -> filtrarProductos(opcion));

        categorias.add(boton);
    }

    superior.add(titulo);
    superior.add(categorias);

    // Panel de productos
    panelProductos = new JPanel(new GridLayout(0, 3, 20, 20));
    panelProductos.setBackground(CREMA);
    panelProductos.setBorder(
        BorderFactory.createEmptyBorder(20, 20, 20, 20)
    );

    JScrollPane desplazamiento = new JScrollPane(panelProductos);
    desplazamiento.setBorder(null);
    desplazamiento.getVerticalScrollBar().setUnitIncrement(16);

    contenido.add(superior, BorderLayout.NORTH);
    contenido.add(desplazamiento, BorderLayout.CENTER);

    // Mostrar todos los productos al iniciar
    filtrarProductos("Todos");

    return contenido;
}
private void cargarProductosPrueba() {

    listaProductos.add(new Producto("Capuccino", 2.500, 10, "Cafés", null));
    listaProductos.add(new Producto("Torta de chocolate", 3.500, 5, "Postres", null));
    listaProductos.add(new Producto("Croissant", 1.800, 15, "Otros", null));
    listaProductos.add(new Producto("Latte frío", 2.800, 8, "Cafés", null));
    listaProductos.add(new Producto("Cheesecake", 3.200, 7, "Postres", null));
    listaProductos.add(new Producto("Mocaccino", 2.900, 12, "Cafés", null));
}

}
