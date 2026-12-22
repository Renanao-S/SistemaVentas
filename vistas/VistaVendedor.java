
package vistas;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import controles.registrarProducto;
import modelo.Producto;

import java.awt.*;
import java.util.ArrayList;

public class VistaVendedor extends JFrame {

    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);
    private final Color BLANCO = new Color(255, 249, 239);

    registrarProducto registrarProducto = new registrarProducto();
    VistaPublico vistaPublico = new VistaPublico();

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
        ImageIcon img = new ImageIcon("src/logo.jpg");
        setIconImage(img.getImage());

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

        JButton btnSalir =  new JButton("Cerrar Sesión");
        btnSalir.setFont(new Font("Arial", Font.PLAIN, 15));
        btnSalir.setForeground(CREMA);
        btnSalir.setBackground(CAFE);
        btnSalir.setBorderPainted(false);
        btnSalir.setFocusPainted(false);

        btnSalir.addActionListener(e ->{
            vistaPublico.setVisible(true);
            dispose();
        });

        panel.add(lblTitulo, BorderLayout.WEST);
        panel.add(btnSalir, BorderLayout.EAST);

        return panel;
    }

    private JPanel crearCatalogo() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(BLANCO);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel lblTitulo = new JLabel("Catálogo de productos");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 21));
        lblTitulo.setForeground(CAFE);

        txtBuscar = new JTextField();
        txtBuscar.setFont(new Font("Arial", Font.PLAIN, 15));
        txtBuscar.setBorder(BorderFactory.createTitledBorder(
        BorderFactory.createLineBorder(TERRACOTA),
        "Buscar producto",
        TitledBorder.DEFAULT_JUSTIFICATION,
        TitledBorder.DEFAULT_POSITION,
        null,
        CAFE
        ));
        txtBuscar.setBackground(BLANCO);
        JButton btnBuscar =new JButton("Buscar");
        btnBuscar.setBackground(TERRACOTA);
        btnBuscar.setForeground(BLANCO);
        btnBuscar.setBorderPainted(false);
        btnBuscar.setFocusPainted(false);

        btnBuscar.addActionListener(e -> {
        String busqueda = txtBuscar.getText();
        if (busqueda != null && !busqueda.trim().isEmpty()) {
            ArrayList<Producto> productos =
                    registrarProducto.buscarProducto(busqueda);
            modeloProductos.setRowCount(0);
            if (!productos.isEmpty()) {
                for (Producto producto : productos) {
                    modeloProductos.addRow(new Object[]{
                        producto.getCodigo(),
                        producto.getNombre(),
                        producto.getCategoria(),
                        producto.getStock(),
                        producto.getPrecio()
                    });
                }
            } else {
                cargarProductos();
                JOptionPane.showMessageDialog(panel,"Producto no encontrados");
            }
        }else{
            cargarProductos();
        }
    });

        String[] columnas = {"Código","Nombre","Categoría","Stock","Precio"};

        modeloProductos = new DefaultTableModel(columnas, 0);
        tablaProductos = new JTable(modeloProductos);

        tablaProductos.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
        setHorizontalAlignment(SwingConstants.CENTER);
        }});
        tablaProductos.setRowHeight(38);
        tablaProductos.setFont(new Font("Arial", Font.PLAIN, 14));
        tablaProductos.getTableHeader().setPreferredSize(new Dimension(0,40));
        tablaProductos.getTableHeader().setBackground(TERRACOTA);
        tablaProductos.getTableHeader().setForeground(BLANCO);
        tablaProductos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        tablaProductos.getTableHeader().setBorder(BorderFactory.createLineBorder(TERRACOTA,1));
        tablaProductos.getTableHeader().setReorderingAllowed(false);
        tablaProductos.setBackground(BLANCO);
        tablaProductos.setGridColor(BLANCO);
        tablaProductos.setSelectionBackground(CREMA);
        tablaProductos.setSelectionForeground(CAFE);

        JScrollPane scroll = new JScrollPane(tablaProductos);
        scroll.getViewport().setBackground(BLANCO);
        scroll.setBorder(BorderFactory.createLineBorder(TERRACOTA,1));

        cargarProductos();

        JPanel superior = new JPanel(new BorderLayout(10, 10));
        superior.setBackground(BLANCO);
        superior.add(lblTitulo, BorderLayout.NORTH);
        superior.add(txtBuscar, BorderLayout.CENTER);
        superior.add(btnBuscar, BorderLayout.SOUTH);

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

        String[] columnas = {"Código", "Nombre", "Cantidad", "Subtotal"};

        modeloCarrito = new DefaultTableModel(columnas, 0);
        tablaCarrito = new JTable(modeloCarrito);

        tablaCarrito.getTableHeader().setPreferredSize(new Dimension(0,40));
        tablaCarrito.getTableHeader().setFont(new Font("Arial",Font.BOLD,14));
        tablaCarrito.getTableHeader().setBorder(BorderFactory.createLineBorder(BLANCO,1));
        tablaCarrito.getTableHeader().setBackground(TERRACOTA);
        tablaCarrito.getTableHeader().setForeground(BLANCO);
        tablaCarrito.getTableHeader().setReorderingAllowed(false);

        tablaCarrito.setRowHeight(35);
        tablaCarrito.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(tablaCarrito);
        scroll.getViewport().setBackground(BLANCO);
        scroll.setBorder(BorderFactory.createLineBorder(TERRACOTA,1));
        
        JLabel lblSubtotal = new JLabel("Subtotal:");
        lblSubtotal.setForeground(Color.WHITE);
        lblSubtotal.setFont(new Font("Arial", Font.PLAIN, 16));
        JTextField txtSubTotal = new JTextField();
        txtSubTotal.setBounds(140,500,150,30);
        txtSubTotal.setFont(new Font("Arial",Font.PLAIN,20));
        txtSubTotal.setHorizontalAlignment(JTextField.RIGHT);
        txtSubTotal.setForeground(BLANCO);
        txtSubTotal.setBackground(TERRACOTA);
        txtSubTotal.setBorder(null);
        txtSubTotal.setEditable(false);
        txtSubTotal.setText("ola");

        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setForeground(Color.WHITE);     
        lblTotal.setFont(new Font("Arial", Font.BOLD, 21));
        JTextField txtTotal = new JTextField();
        txtTotal.setBounds(140,500,150,30);
        txtTotal.setFont(new Font("Arial",Font.BOLD,25));
        txtTotal.setHorizontalAlignment(JTextField.RIGHT);
        txtTotal.setForeground(BLANCO);
        txtTotal.setBackground(TERRACOTA);
        txtTotal.setBorder(null);
        txtTotal.setEditable(false);
        txtTotal.setText("ola");

        JButton btnRealizarVenta = new JButton("REALIZAR VENTA");
        btnRealizarVenta.setBackground(CAFE);
        btnRealizarVenta.setForeground(Color.WHITE);
        btnRealizarVenta.setFont(new Font("Arial", Font.BOLD, 14));
        btnRealizarVenta.setFocusPainted(false);
        btnRealizarVenta.setBorder(BorderFactory.createLineBorder(CAFE,1));

        // Panel del subtotal
        JPanel panelSubtotal = new JPanel(new BorderLayout());
        panelSubtotal.setBackground(TERRACOTA);

        panelSubtotal.add(lblSubtotal, BorderLayout.WEST);
        panelSubtotal.add(txtSubTotal, BorderLayout.CENTER);

        // Panel del total
        JPanel panelTotal = new JPanel(new BorderLayout());
        panelTotal.setBackground(TERRACOTA);

        panelTotal.add(lblTotal, BorderLayout.WEST);
        panelTotal.add(txtTotal, BorderLayout.CENTER);

        // Panel resumen
        JPanel resumen = new JPanel(new GridLayout(3, 1, 5, 5));
        resumen.setBackground(TERRACOTA);

        resumen.add(panelSubtotal);
        resumen.add(panelTotal);
        resumen.add(btnRealizarVenta);
        

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(resumen, BorderLayout.SOUTH);

        return panel;
    }
    public void cargarProductos(){
        modeloProductos.setRowCount(0);
        ArrayList<Producto> productos = registrarProducto.listarProducto();
        for(  Producto producto : productos){
            //String[] columnas = {"Código","nombre","categoría","stock,"Precio"};
            modeloProductos.addRow(new Object[]{
                producto.getCodigo(),
                producto.getNombre(),
                producto.getCategoria(),
                producto.getStock(),
                producto.getPrecio()
            });
        }
    }
}
