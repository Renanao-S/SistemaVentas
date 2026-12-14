
package vistas;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VistaVendedor extends JFrame {

    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);
    private final Color BLANCO = new Color(255, 249, 239);

    private JTable tablaProductos;
    private JTable tablaCarrito;

    private DefaultTableModel modeloProductos;
    private DefaultTableModel modeloCarrito;

    private JTextField txtBuscar;

    public VistaVendedor() {
        setTitle("Sweet Moment - Punto de venta");
        setSize(1200, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(15, 15));

        getContentPane().setBackground(CREMA);

        // Encabezado
        add(crearEncabezado(), BorderLayout.NORTH);

        // Contenido principal
        JPanel contenido = new JPanel(new GridLayout(1, 2, 15, 0));
        contenido.setBackground(CREMA);
        contenido.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        contenido.add(crearCatalogo());
        contenido.add(crearCarrito());

        add(contenido, BorderLayout.CENTER);
    }

    private JPanel crearEncabezado() {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CAFE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JLabel lblTitulo = new JLabel("Sweet Moment");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitulo.setForeground(CREMA);

        JLabel lblVendedor = new JLabel("Vendedor conectado");
        lblVendedor.setFont(new Font("Arial", Font.PLAIN, 15));
        lblVendedor.setForeground(CREMA);

        panel.add(lblTitulo, BorderLayout.WEST);
        panel.add(lblVendedor, BorderLayout.EAST);

        return panel;
    }

    private JPanel crearCatalogo() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(CREMA);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Catálogo de productos");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 21));
        lblTitulo.setForeground(CAFE);

        txtBuscar = new JTextField();
        txtBuscar.setFont(new Font("Arial", Font.PLAIN, 15));
        txtBuscar.setBorder(BorderFactory.createTitledBorder("Buscar producto"));
        txtBuscar.setBackground(CREMA);

        String[] columnas = {"Código","nombre","categoría","Precio"};

        modeloProductos = new DefaultTableModel(columnas, 0);
        tablaProductos = new JTable(modeloProductos);

        tablaProductos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
        setHorizontalAlignment(SwingConstants.CENTER);
        }});
        tablaProductos.setRowHeight(38);
        tablaProductos.getTableHeader().setBackground(TERRACOTA);
        tablaProductos.getTableHeader().setForeground(CREMA);
        tablaProductos.setFont(new Font("Arial", Font.PLAIN, 14));
        tablaProductos.getTableHeader().setPreferredSize(new Dimension(0,40));
        tablaProductos.getTableHeader().setBackground(CREMA);
        tablaProductos.getTableHeader().setForeground(CAFE);

        JScrollPane scroll = new JScrollPane(tablaProductos);
        scroll.getViewport().setBackground(CREMA);

        JPanel superior = new JPanel(new BorderLayout(10, 10));
        superior.setBackground(BLANCO);
        superior.add(lblTitulo, BorderLayout.NORTH);
        superior.add(txtBuscar, BorderLayout.CENTER);

        panel.add(superior, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearCarrito() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(TERRACOTA);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Carrito de compras");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 21));
        lblTitulo.setForeground(Color.WHITE);

        String[] columnas = {"Producto", "Cantidad", "Subtotal"};

        modeloCarrito = new DefaultTableModel(columnas, 0);
        tablaCarrito = new JTable(modeloCarrito);

        tablaCarrito.setRowHeight(35);
        tablaCarrito.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(tablaCarrito);

        JLabel lblSubtotal = new JLabel("Subtotal: $0");
        JLabel lblTotal = new JLabel("Total: $0");

        lblSubtotal.setForeground(Color.WHITE);
        lblTotal.setForeground(Color.WHITE);

        lblSubtotal.setFont(new Font("Arial", Font.PLAIN, 16));
        lblTotal.setFont(new Font("Arial", Font.BOLD, 21));

        JButton btnRealizarVenta = new JButton("REALIZAR VENTA");
        btnRealizarVenta.setBackground(CAFE);
        btnRealizarVenta.setForeground(Color.WHITE);
        btnRealizarVenta.setFont(new Font("Arial", Font.BOLD, 14));
        btnRealizarVenta.setFocusPainted(false);

        JPanel resumen = new JPanel(new GridLayout(3, 1, 5, 5));
        resumen.setBackground(TERRACOTA);

        resumen.add(lblSubtotal);
        resumen.add(lblTotal);
        resumen.add(btnRealizarVenta);

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(resumen, BorderLayout.SOUTH);

        return panel;
    }
}
