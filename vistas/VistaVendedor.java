
package vistas;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import controles.registrarProducto;
import modelo.Producto;

import java.awt.*;
import java.lang.classfile.instruction.ReturnInstruction;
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
    private JTextField txtTotal;
    private JTextField txtSubTotal;

    private DefaultTableModel modeloProductos;
    private DefaultTableModel modeloCarrito;

    private JTextField txtBuscar;

    public VistaVendedor() {
        setTitle("Sweet Moment - Punto de venta");
        setSize(1200, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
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
        tablaProductos.setDefaultEditor(Object.class, null);
        
        tablaProductos.addMouseListener(new MouseAdapter() { //agregar productos al carrito al hacer doble click sobre uno
        public void mouseClicked(MouseEvent e) {
            if (e.getClickCount() == 2) {
                agregarCarrito();
            }
        }
        });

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

        String[] columnas = {"Código", "Nombre", "Cantidad", "Precio"};

        modeloCarrito = new DefaultTableModel(columnas, 0);
        tablaCarrito = new JTable(modeloCarrito);
        tablaCarrito.setDefaultEditor(Object.class, null);
        tablaCarrito.addMouseListener(new MouseAdapter() { //eliminar productos al carrito al hacer doble click sobre uno
        public void mouseClicked(MouseEvent e) {
            if (e.getClickCount() == 2) {
                eliminarCarrito();;
            }
        }
        });

        tablaCarrito.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
        setHorizontalAlignment(SwingConstants.CENTER);
        }});
        tablaCarrito.getTableHeader().setPreferredSize(new Dimension(0,40));
        tablaCarrito.getTableHeader().setFont(new Font("Arial",Font.BOLD,14));
        tablaCarrito.getTableHeader().setBorder(BorderFactory.createLineBorder(BLANCO,1));
        tablaCarrito.getTableHeader().setBackground(TERRACOTA);
        tablaCarrito.getTableHeader().setForeground(BLANCO);
        tablaCarrito.getTableHeader().setReorderingAllowed(false);
        tablaCarrito.setRowHeight(38);
        tablaCarrito.setBackground(BLANCO);
        tablaCarrito.setGridColor(TERRACOTA);
        tablaCarrito.setSelectionBackground(CREMA);
        tablaCarrito.setSelectionForeground(CAFE);

        tablaCarrito.setRowHeight(35);
        tablaCarrito.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(tablaCarrito);
        scroll.getViewport().setBackground(BLANCO);
        scroll.setBorder(BorderFactory.createLineBorder(TERRACOTA,1));
        
        JLabel lblSubtotal = new JLabel("Subtotal:");
        lblSubtotal.setForeground(Color.WHITE);
        lblSubtotal.setFont(new Font("Arial", Font.PLAIN, 16));
        txtSubTotal = new JTextField();
        txtSubTotal.setBounds(140,500,150,30);
        txtSubTotal.setFont(new Font("Arial",Font.PLAIN,20));
        txtSubTotal.setHorizontalAlignment(JTextField.RIGHT);
        txtSubTotal.setForeground(BLANCO);
        txtSubTotal.setBackground(TERRACOTA);
        txtSubTotal.setBorder(null);
        txtSubTotal.setEditable(false);
        txtSubTotal.setText("0.0");

        JLabel lblTotal = new JLabel("Total:");
        lblTotal.setForeground(Color.WHITE);     
        lblTotal.setFont(new Font("Arial", Font.BOLD, 21));
        txtTotal = new JTextField();
        txtTotal.setBounds(140,500,150,30);
        txtTotal.setFont(new Font("Arial",Font.BOLD,25));
        txtTotal.setHorizontalAlignment(JTextField.RIGHT);
        txtTotal.setForeground(BLANCO);
        txtTotal.setBackground(TERRACOTA);
        txtTotal.setBorder(null);
        txtTotal.setEditable(false);
        txtTotal.setText("0.0");

        JButton btnRealizarVenta = new JButton("REALIZAR VENTA");
        btnRealizarVenta.setBackground(CAFE);
        btnRealizarVenta.setForeground(Color.WHITE);
        btnRealizarVenta.setFont(new Font("Arial", Font.BOLD, 14));
        btnRealizarVenta.setFocusPainted(false);
        btnRealizarVenta.setBorder(BorderFactory.createLineBorder(CAFE,1));
        btnRealizarVenta.addActionListener(e ->{
            MetodoPago metodo = new MetodoPago();
            metodo.setVisible(true);
        });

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
            if(producto.getStock() <= 0){
                continue;
            }else{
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
        public void agregarCarrito(){
        int producto_fila = tablaProductos.getSelectedRow();
        if(producto_fila == -1){
            return;
        }
        String codigo = tablaProductos.getValueAt(producto_fila, 0).toString();
        String nombre = tablaProductos.getValueAt(producto_fila, 1).toString();
        int stock = Integer.parseInt(tablaProductos.getValueAt(producto_fila, 3).toString());
        double precio = Double.parseDouble(tablaProductos.getValueAt(producto_fila, 4).toString());
        boolean existe = false;
        for(int i = 0; i < modeloCarrito.getRowCount(); i++){
            String codigo_carrito = modeloCarrito.getValueAt(i, 0).toString();
            if(codigo.equals(codigo_carrito)){
                int cantidad = Integer.parseInt(modeloCarrito.getValueAt(i, 2).toString());
                if(cantidad + 1 > stock){
                    JOptionPane.showMessageDialog(this, "Stock insuficiente");
                    return;
                }
                cantidad++;
                 modeloCarrito.setValueAt(cantidad, i, 2);
                modeloCarrito.setValueAt(precio * cantidad, i, 3);
                existe = true;
                break;
            }
        }
        if(!existe){
            modeloCarrito.addRow(new Object[]{
            codigo,
            nombre,
            1,
            precio
        });
        }
        calcularTotal();
        
    }
    public void eliminarCarrito(){
    int fila_seleccionada = tablaCarrito.getSelectedRow();
    if(fila_seleccionada == -1){
        return;
    }
    int cantidad_producto = Integer.parseInt(
        modeloCarrito.getValueAt(fila_seleccionada, 2).toString()
    );
    double precio = Double.parseDouble(
        modeloCarrito.getValueAt(fila_seleccionada, 3).toString()
    );
    if(cantidad_producto <= 1){
        modeloCarrito.removeRow(fila_seleccionada);
    }else{
        cantidad_producto--;
        modeloCarrito.setValueAt(
            cantidad_producto,
            fila_seleccionada,
            2
        );
        double nuevoPrecio = precio / (cantidad_producto + 1) * cantidad_producto;
        modeloCarrito.setValueAt(
            nuevoPrecio,
            fila_seleccionada,
            3
        );
    }
    calcularTotal();
    }
    public void calcularTotal(){
    double subtotal = 0.0;
    for(int i = 0; i < modeloCarrito.getRowCount(); i++){
        double precio_producto = Double.parseDouble(
            modeloCarrito.getValueAt(i, 3).toString()
        );
        subtotal += precio_producto;
    }
    txtSubTotal.setText("$" + subtotal);
    Double iva = subtotal * 0.19;
    long total = Math.round(subtotal + iva);
    txtTotal.setText("$" + total);
}
    
}
