
package vistas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import modelo.Producto;
import controles.registrarProducto;

public class VistaPublico extends JFrame {

    // Colores de Sweet Moment
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);

    private ArrayList<Producto> listaProductos = new ArrayList<>();
    private JPanel panelProductos;

    // Instancia para consultar los productos
    private registrarProducto registro = new registrarProducto();

    public VistaPublico() {

        setTitle("Sweet Moment");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);
        ImageIcon img = new ImageIcon("src/logo.jpg");
        setIconImage(img.getImage());

        // Cargar productos desde la base de datos
        cargarProductos();

        // Panel principal
        JPanel principal = new JPanel(new BorderLayout());
        principal.setBackground(CREMA);

        // Agregamos las secciones
        principal.add(crearEncabezado(), BorderLayout.NORTH);
        principal.add(crearContenido(), BorderLayout.CENTER);

        add(principal);
    }

    private void cargarProductos() {

        listaProductos = registro.listarProducto();

        if (listaProductos == null) {
            listaProductos = new ArrayList<>();
            System.out.println("No se pudieron cargar los productos.");
        }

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

        // Botón para iniciar sesión
        JButton btnIniciarSesion = new JButton("Iniciar Sesion");

        btnIniciarSesion.setForeground(CREMA);
        btnIniciarSesion.setBackground(CAFE);
        btnIniciarSesion.setBorderPainted(false);
        btnIniciarSesion.setFocusPainted(false);
        btnIniciarSesion.setFont(new Font("Arial", Font.PLAIN, 14));

        navegacion.add(btnIniciarSesion);

        btnIniciarSesion.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                VistaLogin vistaLogin = new VistaLogin();
                vistaLogin.setVisible(true);
                dispose();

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
                (producto.getCategoria() != null &&
                 producto.getCategoria().equalsIgnoreCase(categoria))) {

                panelProductos.add(
                    new TarjetaProducto(producto)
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

        superior.setLayout(
            new BoxLayout(superior, BoxLayout.Y_AXIS)
        );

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

        String[] opciones = {
            "Todos",
            "Cafés",
            "Postres",
            "Bebidas"
        };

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
        panelProductos = new JPanel(
            new GridLayout(0, 3, 20, 20)
        );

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

}
