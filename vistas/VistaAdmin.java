package vistas;

import java.awt.Color;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JTabbedPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.Dimension;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.SwingConstants;
import java.awt.Component;
import javax.swing.plaf.basic.BasicScrollBarUI;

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
        pestañas.setBackground(CAFE);
        pestañas.setForeground(Color.WHITE);
        add(pestañas);

        pestañas.addTab("Usuarios", crearPanelUsuario());
        pestañas.addTab("Productos", crearPanelProductos());
        pestañas.addTab("Dashboard", crearPanelDashboard());

    }
    private JPanel crearPanelUsuario() {
    // Panel principal de usuarios
    JPanel panelUsuarios = new JPanel();
    panelUsuarios.setBackground(CREMA);
    panelUsuarios.setLayout(new BorderLayout(15, 15));

    JLabel titulo = new JLabel("Panel de Administración de Usuarios");
    titulo.setFont(new Font("Serif", Font.BOLD, 32));
    titulo.setForeground(CAFE);
    titulo.setBorder(
        BorderFactory.createEmptyBorder(25, 30, 15, 30)
    );
    panelUsuarios.add(titulo, BorderLayout.NORTH);

    // Columnas de la tabla
    String[] columnas = {"RUT", "Nombre", "Apellido", "Correo"," Rol"};

    DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

    // Datos de prueba para visualizar la tabla
    modelo.addRow(new Object[]{"12.345.678-9", "Usuario 1", "Apellido 1", "correo1@gmail.com", "Administrador"});
    modelo.addRow(new Object[]{"13.456.789-0", "Usuario 2", "Apellido 2", "correo2@gmail.com", "Usuario"});
    modelo.addRow(new Object[]{"14.567.890-1", "Usuario 3", "Apellido 3", "correo3@gmail.com", "Vendedor"});
    modelo.addRow(new Object[]{"15.678.901-2", "Usuario 4", "Apellido 5", "correo4@gmail.com", "Vendedor"});

    // Crear tabla
    JTable tablaUsuario = new JTable(modelo);
    tablaUsuario.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
        setHorizontalAlignment(SwingConstants.CENTER);
    }});
    tablaUsuario.setRowHeight(40);
    tablaUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
    tablaUsuario.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
    tablaUsuario.setForeground(CAFE);
    tablaUsuario.setBackground(Color.WHITE);
    tablaUsuario.setGridColor(CREMA);
    tablaUsuario.setSelectionBackground(TERRACOTA);
    tablaUsuario.setSelectionForeground(CREMA);
    tablaUsuario.setBorder(BorderFactory.createLineBorder(TERRACOTA, 1));

    // Encabezado de la tabla
    tablaUsuario.getTableHeader().setBackground(CAFE);
    tablaUsuario.getTableHeader().setBorder(BorderFactory.createLineBorder(CAFE, 1));;
    tablaUsuario.getTableHeader().setPreferredSize(new Dimension(0,40));
    tablaUsuario.getTableHeader().setForeground(Color.WHITE);
    tablaUsuario.getTableHeader().setFont(new Font("Serif", Font.BOLD, 13));
    tablaUsuario.getTableHeader().setReorderingAllowed(false);

    // Panel que contiene la tabla
    JScrollPane scrollTabla = new JScrollPane(tablaUsuario);
    scrollTabla.setPreferredSize(new Dimension(1000, 500));
    scrollTabla.setBorder(BorderFactory.createLineBorder(CREMA, 1));
    scrollTabla.getViewport().setBackground(CREMA);
    JPanel contenedorTabla = new JPanel(new GridBagLayout());
    contenedorTabla.setBackground(CREMA);
    contenedorTabla.add(scrollTabla);

    // Panel de botones
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
    panelBotones.setBackground(CREMA);

    JButton btnAgregar = new JButton("Agregar");
    JButton btnEliminar = new JButton("Eliminar");
    JButton btnModificar = new JButton("Modificar");

    // Estilo de botones
    JButton[] botones = {btnAgregar, btnEliminar, btnModificar};

    for (JButton boton : botones) {
        boton.setBackground(TERRACOTA);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setPreferredSize(new Dimension(130, 40));
        panelBotones.add(boton);
    }

    JPanel panelCentral = new JPanel();
    panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
    panelCentral.setBackground(CREMA);

    contenedorTabla.setAlignmentX(Component.CENTER_ALIGNMENT);
    contenedorTabla.setMaximumSize(contenedorTabla.getPreferredSize());

    panelCentral.add(contenedorTabla);
    panelCentral.add(panelBotones);

    panelUsuarios.add(panelCentral, BorderLayout.CENTER);

    //Lógica para agregar, eliminar y modificar usuarios se implementará aquí
    btnAgregar.addActionListener(e -> {
        // Lógica para agregar un usuario
        JFrame nuevoUsuario = new JFrame("Agregar Usuario");
        nuevoUsuario.setSize(400, 600);
        nuevoUsuario.setLocationRelativeTo(null);
        nuevoUsuario.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        nuevoUsuario.setResizable(false);
        nuevoUsuario.setVisible(true);
        JPanel panelAgregar = new JPanel();
        panelAgregar.setLayout(null);
        panelAgregar.setBackground(CREMA);

        JLabel lblTitulo = new JLabel("Agregar Usuario");
        lblTitulo.setFont(new Font("Serif", Font.BOLD, 24));
        lblTitulo.setForeground(CAFE);
        lblTitulo.setBounds(100, 20, 300, 30);
        panelAgregar.add(lblTitulo);
        
        JLabel lblRut = new JLabel("RUT:");
        lblRut.setFont(new Font("Arial", Font.BOLD, 14));
        lblRut.setBounds(70, 70, 100, 30);
        lblRut.setForeground(TERRACOTA);
        panelAgregar.add(lblRut);
        JTextField txtRut = new JTextField();
        txtRut.setFont(new Font("Arial", Font.PLAIN, 14));
        txtRut.setForeground(CAFE);
        txtRut.setBorder(BorderFactory.createLineBorder(CAFE, 1));
        txtRut.setBounds(70, 100, 250, 30);
        panelAgregar.add(txtRut);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
        lblNombre.setBounds(70, 140, 100, 30);
        lblNombre.setForeground(TERRACOTA);
        panelAgregar.add(lblNombre);
        JTextField txtNombre = new JTextField();
        txtNombre.setFont(new Font("Arial", Font.PLAIN, 14));
        txtNombre.setForeground(CAFE);
        txtNombre.setBorder(BorderFactory.createLineBorder(CAFE, 1));
        txtNombre.setBounds(70, 170, 250, 30);
        panelAgregar.add(txtNombre);

        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(new Font("Arial", Font.BOLD, 14));
        lblApellido.setBounds(70, 210, 100, 30);
        lblApellido.setForeground(TERRACOTA);
        panelAgregar.add(lblApellido);
        JTextField txtApellido = new JTextField();
        txtApellido.setFont(new Font("Arial", Font.PLAIN, 14));
        txtApellido.setForeground(CAFE);
        txtApellido.setBorder(BorderFactory.createLineBorder(CAFE, 1));
        txtApellido.setBounds(70, 240, 250, 30);
        panelAgregar.add(txtApellido);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setFont(new Font("Arial", Font.BOLD, 14));
        lblCorreo.setBounds(70, 280, 100, 30);
        lblCorreo.setForeground(TERRACOTA);
        panelAgregar.add(lblCorreo);
        JTextField txtCorreo = new JTextField();
        txtCorreo.setFont(new Font("Arial", Font.PLAIN, 14));
        txtCorreo.setForeground(CAFE);
        txtCorreo.setBorder(BorderFactory.createLineBorder(CAFE, 1));
        txtCorreo.setBounds(70, 310, 250, 30);
        panelAgregar.add(txtCorreo);

        JLabel lblContraseña = new JLabel("Contraseña:");
        lblContraseña.setFont(new Font("Arial", Font.BOLD, 14));
        lblContraseña.setBounds(70, 350, 100, 30);
        lblContraseña.setForeground(TERRACOTA);
        panelAgregar.add(lblContraseña);
        JTextField txtContraseña = new JTextField();
        txtContraseña.setFont(new Font("Arial", Font.PLAIN, 14));
        txtContraseña.setForeground(CAFE);
        txtContraseña.setBorder(BorderFactory.createLineBorder(CAFE, 1));
        txtContraseña.setBounds(70, 380, 250, 30);
        panelAgregar.add(txtContraseña);
        
        JLabel lblRol = new JLabel("Rol:");
        lblRol.setFont(new Font("Arial", Font.BOLD, 14));
        lblRol.setBounds(70, 420, 100, 30);
        lblRol.setForeground(TERRACOTA);
        panelAgregar.add(lblRol);
        String[]  roles = {"Seleccionar rol","Administrador", "Usuario", "Vendedor"};
        JComboBox<String> cmbRol = new JComboBox<>(roles);
        cmbRol.setFont(new Font("Arial", Font.PLAIN, 14));
        cmbRol.setForeground(CAFE);
        cmbRol.setBorder(BorderFactory.createLineBorder(CAFE, 1));
        cmbRol.setBounds(70, 450, 250, 30);
        panelAgregar.add(cmbRol);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBackground(TERRACOTA);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
        btnGuardar.setBorder(null);
        btnGuardar.setBounds(120, 500, 150, 40);
        panelAgregar.add(btnGuardar);
        btnGuardar.addActionListener(ex ->{
            if(txtRut.getText().isEmpty() || txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty() || txtCorreo.getText().isEmpty() || cmbRol.getSelectedIndex() == 0){
                JOptionPane.showMessageDialog(nuevoUsuario, "Por favor complete todos los campos.", "Error", JOptionPane.ERROR_MESSAGE);
            }else{
                modelo.addRow(new Object[]{
                txtRut.getText(),
                txtNombre.getText(),
                txtApellido.getText(),
                txtCorreo.getText(),
                cmbRol.getSelectedItem().toString()
            });
                JOptionPane.showMessageDialog(nuevoUsuario, "Usuario agregado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                nuevoUsuario.dispose();
            }
        });

        nuevoUsuario.add(panelAgregar);
        
        
    });
    return panelUsuarios;
    
}

//---------------------------------------------------------------------------------------------------------

        private JPanel crearPanelProductos(){
            //Panel de productos
            JPanel panelProductos = new JPanel();
            panelProductos.setBackground(CREMA);
            panelProductos.setLayout(new BorderLayout(15, 15));

            JLabel titulo = new JLabel("Panel de Administración de Productos");
            titulo.setFont(new Font("Serif", Font.BOLD, 32));
            titulo.setForeground(CAFE);
            titulo.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 15, 30)
            );
            panelProductos.add(titulo, BorderLayout.NORTH);

            // Columnas de la tabla
            String[] columnas = {"ID", "Nombre", "Descripción","Stock","Precio"};

            DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

            // Datos de prueba para visualizar la tabla
            modelo.addRow(new Object[]{"1", "Producto 1", "Descripción 1", "10", "$10.00"});
            modelo.addRow(new Object[]{"2", "Producto 2", "Descripción 2", "20", "$20.00"});
            modelo.addRow(new Object[]{"3", "Producto 3", "Descripción 3", "10","$30.00"});
            modelo.addRow(new Object[]{"4", "Producto 4", "Descripción 4", "40","$40.00"});

            // Crear tabla
            JTable tablaProducto = new JTable(modelo);
            tablaProducto.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
                setHorizontalAlignment(SwingConstants.CENTER);
            }});
            tablaProducto.setRowHeight(40);
            tablaProducto.setFont(new Font("Arial", Font.PLAIN, 13));
            tablaProducto.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
            tablaProducto.setForeground(CAFE);
            tablaProducto.setBackground(Color.WHITE);
            tablaProducto.setGridColor(CREMA);
            tablaProducto.setSelectionBackground(TERRACOTA);
            tablaProducto.setSelectionForeground(CREMA);
            tablaProducto.setBorder(BorderFactory.createLineBorder(TERRACOTA, 1));

            // Encabezado de la tabla
            tablaProducto.getTableHeader().setBackground(CAFE);
            tablaProducto.getTableHeader().setBorder(BorderFactory.createLineBorder(CAFE, 1));;
            tablaProducto.getTableHeader().setPreferredSize(new Dimension(0,40));
            tablaProducto.getTableHeader().setForeground(Color.WHITE);
            tablaProducto.getTableHeader().setFont(new Font("Serif", Font.BOLD, 13));
            tablaProducto.getTableHeader().setReorderingAllowed(false);

            // Panel que contiene la tabla
            JScrollPane scrollTabla = new JScrollPane(tablaProducto);
            scrollTabla.setPreferredSize(new Dimension(1000, 500));
            scrollTabla.setBorder(BorderFactory.createLineBorder(CREMA, 1));
            scrollTabla.getViewport().setBackground(CREMA);
            JPanel contenedorTabla = new JPanel(new GridBagLayout());
            contenedorTabla.setBackground(CREMA);
            contenedorTabla.add(scrollTabla);

            // Panel de botones
            JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
            panelBotones.setBackground(CREMA);

            JButton btnAgregar = new JButton("Agregar");
            JButton btnEliminar = new JButton("Eliminar");
            JButton btnModificar = new JButton("Modificar");

            // Estilo de botones
            JButton[] botones = {btnAgregar, btnEliminar, btnModificar};

            for (JButton boton : botones) {
                boton.setBackground(TERRACOTA);
                boton.setForeground(Color.WHITE);
                boton.setFont(new Font("Arial", Font.BOLD, 13));
                boton.setFocusPainted(false);
                boton.setBorderPainted(false);
                boton.setPreferredSize(new Dimension(130, 40));
                panelBotones.add(boton);
            }

            JPanel panelCentral = new JPanel();
            panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
            panelCentral.setBackground(CREMA);

            contenedorTabla.setAlignmentX(Component.CENTER_ALIGNMENT);
            contenedorTabla.setMaximumSize(contenedorTabla.getPreferredSize());

            panelCentral.add(contenedorTabla);
            panelCentral.add(panelBotones);

            panelProductos.add(panelCentral, BorderLayout.CENTER);
            return panelProductos;
        }

//---------------------------------------------------------------------------------------------------------

        private JPanel crearPanelDashboard(){
            //Panel Dashboard
            JPanel panelDashboard = new JPanel();
            panelDashboard.setBackground(CREMA);
            panelDashboard.setLayout(new BorderLayout(15, 15));

            JLabel titulo = new JLabel("Panel de Administración");
            titulo.setFont(new Font("Serif", Font.BOLD, 32));
            titulo.setForeground(CAFE);
            titulo.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 15, 30)
            );
            panelDashboard.add(titulo, BorderLayout.NORTH);

            return panelDashboard;
        }
    
}
