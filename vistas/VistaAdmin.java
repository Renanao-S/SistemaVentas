package vistas;

import java.awt.Color;
import java.awt.Font;
import modelo.Usuario;
import controles.registrarUsuario;
import controles.Encriptar;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.JTabbedPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.Checkbox;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.awt.Dimension;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.SwingConstants;
import java.awt.Component;
import java.awt.Image;
import java.io.File;
import java.util.ArrayList;

public class VistaAdmin extends JFrame {
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);
    private DefaultTableModel modelo;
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
    //instancia universal al CRUD de usuarios
    registrarUsuario registrarUsuario = new registrarUsuario();

    public void cargarUsuarios(){
        modelo.setRowCount(0);
        registrarUsuario registrarUsuario= new registrarUsuario();
        ArrayList<Usuario> usuarios = registrarUsuario.listarUsuario();
        for(  Usuario usuario : usuarios){
            modelo.addRow(new Object[]{
                usuario.getRut(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getCorreo(),
                usuario.getRol(),
                usuario.getEstado()
            });
        }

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
    String[] columnas = {"RUT", "Nombre", "Apellido", "Correo"," Rol", "Estado"};

    modelo = new DefaultTableModel(columnas, 0);

    // Crear tabla
    JTable tablaUsuario = new JTable(modelo);
    tablaUsuario.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
        setHorizontalAlignment(SwingConstants.CENTER);
    }});
    tablaUsuario.setRowHeight(40);
    tablaUsuario.setFont(new Font("Arial", Font.PLAIN, 13));
    tablaUsuario.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
    tablaUsuario.setForeground(CAFE);
    tablaUsuario.setBackground(new Color(255, 249, 239));
    tablaUsuario.setGridColor(CREMA);
    tablaUsuario.setSelectionBackground(TERRACOTA);
    tablaUsuario.setSelectionForeground(Color.WHITE);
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

    cargarUsuarios();

    // Panel de botones
    JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
    panelBotones.setBackground(CREMA);

    JButton btnAgregar = new JButton("Agregar");
    JButton btnEliminar = new JButton("Eliminar");
    JButton btnModificar = new JButton("Modificar");
    JButton btnBuscar = new JButton("Buscar");

    // Estilo de botones
    JButton[] botones = {btnAgregar, btnEliminar, btnModificar, btnBuscar};

    for (JButton boton : botones) {
        boton.setBackground(TERRACOTA);
        boton.setForeground(Color.WHITE);
        boton.setFont(new Font("Arial", Font.BOLD, 13));
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setPreferredSize(new Dimension(120, 40));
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

    //Lógica para eliminar usuarios
    btnEliminar.addActionListener(e ->{
            int seleccion = tablaUsuario.getSelectedRow();
            if(seleccion >= 0){
                int respuesta = JOptionPane.showConfirmDialog(panelUsuarios, "¿Desea eliminar el usuario?","Eliminar",JOptionPane.YES_NO_OPTION);
                if(respuesta == 0){
                    String rutElegido = tablaUsuario.getValueAt(seleccion, 0).toString();
                    if(registrarUsuario.eliminarUsuario(rutElegido)){
                        JOptionPane.showMessageDialog(panelUsuarios, "Usuario eliminado con éxito","Éxito",JOptionPane.INFORMATION_MESSAGE);
                        modelo.removeRow(seleccion);
                    }else{
                        JOptionPane.showMessageDialog(panelUsuarios, "El usuario no se ha podido eliminar");
                    }
                }else{
                    JOptionPane.showMessageDialog(panelUsuarios, "El usuario no se ha podido eliminar");
                }
            }else
                JOptionPane.showMessageDialog(panelUsuarios, "Debe seleccionar una fila existente","Error",JOptionPane.ERROR_MESSAGE);
        });

    btnBuscar.addActionListener(e ->{
        String busqueda = JOptionPane.showInputDialog("Buscar Usuario").trim();
        if(busqueda != null && !busqueda.trim().isEmpty()){
            Usuario usuario = registrarUsuario.buscarUsuario(busqueda);
            if(usuario != null){
                modelo.setRowCount(0);

                modelo.addRow(new Object[]{
                    usuario.getRut(),
                    usuario.getNombre(),
                    usuario.getApellido(),
                    usuario.getCorreo(),
                    usuario.getRol(),
                    usuario.getEstado()
                });
            }else{
                cargarUsuarios();
                JOptionPane.showMessageDialog(panelUsuarios, "Usuario no encontrado");
            }
        }
    });

    
    btnModificar.addActionListener(e -> {
        int seleccion = tablaUsuario.getSelectedRow();
        if (seleccion >= 0) {
            String codigo_anterior = modelo.getValueAt(seleccion, 0).toString();

            JFrame nuevoUsuario = new JFrame("Modificar Usuario");
            nuevoUsuario.setSize(400, 560);
            nuevoUsuario.setLocationRelativeTo(null);
            nuevoUsuario.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            nuevoUsuario.setResizable(false);

            JPanel panelModificar = new JPanel();
            panelModificar.setLayout(null);
            panelModificar.setBackground(CREMA);

            JLabel lblTitulo = new JLabel("Modificar Usuario");
            lblTitulo.setFont(new Font("Serif", Font.BOLD, 24));
            lblTitulo.setForeground(CAFE);
            lblTitulo.setBounds(100, 20, 300, 30);
            panelModificar.add(lblTitulo);

            JLabel lblRut = new JLabel("RUT:");
            lblRut.setFont(new Font("Arial", Font.BOLD, 14));
            lblRut.setBounds(70, 70, 100, 30);
            lblRut.setForeground(TERRACOTA);
            panelModificar.add(lblRut);
            JTextField txtRut = new JTextField();
            txtRut.setFont(new Font("Arial", Font.PLAIN, 14));
            txtRut.setForeground(CAFE);
            txtRut.setBorder(BorderFactory.createLineBorder(CAFE, 1));
            txtRut.setBounds(70, 100, 250, 30);
            panelModificar.add(txtRut);

            JLabel lblNombre = new JLabel("Nombre:");
            lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
            lblNombre.setBounds(70, 140, 100, 30);
            lblNombre.setForeground(TERRACOTA);
            panelModificar.add(lblNombre);
            JTextField txtNombre = new JTextField();
            txtNombre.setFont(new Font("Arial", Font.PLAIN, 14));
            txtNombre.setForeground(CAFE);
            txtNombre.setBorder(BorderFactory.createLineBorder(CAFE, 1));
            txtNombre.setBounds(70, 170, 250, 30);
            panelModificar.add(txtNombre);

            JLabel lblApellido = new JLabel("Apellido:");
            lblApellido.setFont(new Font("Arial", Font.BOLD, 14));
            lblApellido.setBounds(70, 210, 100, 30);
            lblApellido.setForeground(TERRACOTA);
            panelModificar.add(lblApellido);
            JTextField txtApellido = new JTextField();
            txtApellido.setFont(new Font("Arial", Font.PLAIN, 14));
            txtApellido.setForeground(CAFE);
            txtApellido.setBorder(BorderFactory.createLineBorder(CAFE, 1));
            txtApellido.setBounds(70, 240, 250, 30);
            panelModificar.add(txtApellido);

            JLabel lblCorreo = new JLabel("Correo:");
            lblCorreo.setFont(new Font("Arial", Font.BOLD, 14));
            lblCorreo.setBounds(70, 280, 100, 30);
            lblCorreo.setForeground(TERRACOTA);
            panelModificar.add(lblCorreo);
            JTextField txtCorreo = new JTextField();
            txtCorreo.setFont(new Font("Arial", Font.PLAIN, 14));
            txtCorreo.setForeground(CAFE);
            txtCorreo.setBorder(BorderFactory.createLineBorder(CAFE, 1));
            txtCorreo.setBounds(70, 310, 250, 30);
            panelModificar.add(txtCorreo);

            JLabel lblRol = new JLabel("Rol:");
            lblRol.setFont(new Font("Arial", Font.BOLD, 14));
            lblRol.setBounds(70, 340, 100, 30);
            lblRol.setForeground(TERRACOTA);
            panelModificar.add(lblRol);
            String[] roles = {
                "ADMINISTRADOR",
                "CLIENTE",
                "VENDEDOR"
            };
            JComboBox<String> cmbRol = new JComboBox<>(roles);
            cmbRol.setFont(new Font("Arial", Font.PLAIN, 14));
            cmbRol.setForeground(CAFE);
            cmbRol.setBorder(BorderFactory.createLineBorder(CAFE, 1));
            cmbRol.setBounds(70, 380, 250, 30);
            panelModificar.add(cmbRol);

            JCheckBox isActivo = new JCheckBox("Activo");
            isActivo.setBounds(70, 420, 100, 30);
            isActivo.setFont(new Font("Arial", Font.BOLD, 14));
            isActivo.setBackground(CREMA);
            isActivo.setForeground(TERRACOTA);
            panelModificar.add(isActivo);

            JButton btnGuardarModificar = new JButton("Guardar");
            btnGuardarModificar.setBackground(TERRACOTA);
            btnGuardarModificar.setForeground(Color.WHITE);
            btnGuardarModificar.setFont(new Font("Arial", Font.BOLD, 14));
            btnGuardarModificar.setBorder(null);
            btnGuardarModificar.setBounds(120, 460, 150, 40);
            panelModificar.add(btnGuardarModificar);

            txtRut.setText(modelo.getValueAt(seleccion, 0).toString());
            txtNombre.setText(modelo.getValueAt(seleccion, 1).toString());
            txtApellido.setText(modelo.getValueAt(seleccion, 2).toString());
            txtCorreo.setText(modelo.getValueAt(seleccion, 3).toString());
            cmbRol.setSelectedItem(modelo.getValueAt(seleccion, 4));
            isActivo.setSelected(
                modelo.getValueAt(seleccion, 5).toString().equals("ACTIVO")
            );
            btnGuardarModificar.addActionListener(ex -> {
                String estado;
                if (isActivo.isSelected()) {
                    estado = "ACTIVO";
                } else {
                    estado = "INACTIVO";
                }
                Usuario usuario = new Usuario(
                    txtRut.getText(),
                    txtNombre.getText(),
                    txtApellido.getText(),
                    txtCorreo.getText(),
                    null,
                    cmbRol.getSelectedItem().toString(),
                    estado
                );
                if (registrarUsuario.modificarUsuario(codigo_anterior, usuario)) {
                    // Actualizar la tabla
                    modelo.setValueAt(usuario.getRut(), seleccion, 0);
                    modelo.setValueAt(usuario.getNombre(), seleccion, 1);
                    modelo.setValueAt(usuario.getApellido(), seleccion, 2);
                    modelo.setValueAt(usuario.getCorreo(), seleccion, 3);
                    modelo.setValueAt(usuario.getRol(), seleccion, 4);
                    modelo.setValueAt(usuario.getEstado(), seleccion, 5);
                    JOptionPane.showMessageDialog(nuevoUsuario,"Usuario modificado correctamente");
                    nuevoUsuario.dispose();
                } else {
                    JOptionPane.showMessageDialog(nuevoUsuario,"El usuario no se pudo modificar","Error",JOptionPane.ERROR_MESSAGE);
                }
            });

            // 6. Agregar el panel y mostrar la ventana
            nuevoUsuario.add(panelModificar);
            nuevoUsuario.setVisible(true);

        } else {

            JOptionPane.showMessageDialog(
                null,
                "Debe escoger una fila existente",
                "Fila inválida",
                JOptionPane.ERROR_MESSAGE
            );
        }
    });



    //Lógica para agregar usuarios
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
                int largo = txtRut.getText().length();
                if(largo == 10){
                    String contraseñaHash = Encriptar.encriptarContraseña(
                txtContraseña.getText()
);
                //Lógica para añadir usuarios a la base de datos
                Usuario usuario = new Usuario(
                    txtRut.getText(),
                    txtNombre.getText(),
                    txtApellido.getText(),
                    txtCorreo.getText(),
                    contraseñaHash,
                    cmbRol.getSelectedItem().toString().toUpperCase(),
                    "ACTIVO" // estado por defecto
                );  
                registrarUsuario control = new registrarUsuario();
                boolean exito = control.guardarUsuario(usuario);
                if(exito){
                    JOptionPane.showMessageDialog(nuevoUsuario,"Usuario aregado correctamente");
                    modelo.addRow(new Object[]{
                    usuario.getRut(),
                    usuario.getNombre(),
                    usuario.getApellido(),
                    usuario.getCorreo(),
                    usuario.getRol(),
                    usuario.getEstado()});
                }else{
                    JOptionPane.showMessageDialog(nuevoUsuario, "Error al agregar usuario","Error",JOptionPane.ERROR_MESSAGE);
                }        
                nuevoUsuario.dispose();
                }
            }
            JOptionPane.showMessageDialog(panelAgregar, "El formato del rut debe ser de 9 u 10 caracteres","Formato inválido",JOptionPane.ERROR_MESSAGE);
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
            String[] columnas = {"ID", "Nombre","Stock","Precio","Categoría"};

            DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

            // Datos de prueba para visualizar la tabla
            modelo.addRow(new Object[]{"1", "Producto 1", "10", "$10.00", "Liquídos"});
            modelo.addRow(new Object[]{"2", "Producto 2", "20", "$20.00", "Postres"});
            modelo.addRow(new Object[]{"3", "Producto 3", "10", "$30.00", "Postres"});
            modelo.addRow(new Object[]{"4", "Producto 4", "40", "$40.00", "Postres"});

            // Crear tabla
            JTable tablaProducto = new JTable(modelo);
            tablaProducto.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
                setHorizontalAlignment(SwingConstants.CENTER);
            }});
            tablaProducto.setRowHeight(40);
            tablaProducto.setFont(new Font("Arial", Font.PLAIN, 13));
            tablaProducto.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
            tablaProducto.setForeground(CAFE);
            tablaProducto.setBackground(new Color(255, 249, 239));
            tablaProducto.setGridColor(CREMA);
            tablaProducto.setSelectionBackground(TERRACOTA);
            tablaProducto.setSelectionForeground(Color.WHITE);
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

            //Lógica para agregar, eliminar y modificar productos se implementará aquí
            btnAgregar.addActionListener(e -> {

    // Ventana para agregar producto
    JFrame nuevoProducto = new JFrame("Agregar Producto");
    nuevoProducto.setSize(400, 750);
    nuevoProducto.setLocationRelativeTo(null);
    nuevoProducto.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
    nuevoProducto.setResizable(false);

    JPanel panelAgregar = new JPanel();
    panelAgregar.setLayout(null);
    panelAgregar.setBackground(CREMA);

    // Título
    JLabel lblTitulo = new JLabel("Agregar Producto");
    lblTitulo.setFont(new Font("Serif", Font.BOLD, 24));
    lblTitulo.setForeground(CAFE);
    lblTitulo.setBounds(100, 20, 300, 30);
    panelAgregar.add(lblTitulo);

    // Código
    JLabel lblCodigo = new JLabel("Código:");
    lblCodigo.setFont(new Font("Arial", Font.BOLD, 14));
    lblCodigo.setBounds(70, 70, 100, 30);
    lblCodigo.setForeground(TERRACOTA);
    panelAgregar.add(lblCodigo);

    JTextField txtCodigo = new JTextField();
    txtCodigo.setFont(new Font("Arial", Font.PLAIN, 14));
    txtCodigo.setForeground(CAFE);
    txtCodigo.setBorder(BorderFactory.createLineBorder(CAFE, 1));
    txtCodigo.setBounds(70, 100, 250, 30);
    panelAgregar.add(txtCodigo);

    // Nombre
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

    // Stock
    JLabel lblStock = new JLabel("Stock:");
    lblStock.setFont(new Font("Arial", Font.BOLD, 14));
    lblStock.setBounds(70, 210, 100, 30);
    lblStock.setForeground(TERRACOTA);
    panelAgregar.add(lblStock);

    JTextField txtStock = new JTextField();
    txtStock.setFont(new Font("Arial", Font.PLAIN, 14));
    txtStock.setForeground(CAFE);
    txtStock.setBorder(BorderFactory.createLineBorder(CAFE, 1));
    txtStock.setBounds(70, 240, 250, 30);
    panelAgregar.add(txtStock);

    // Categoría
    JLabel lblCategoria = new JLabel("Categoría:");
    lblCategoria.setFont(new Font("Arial", Font.BOLD, 14));
    lblCategoria.setBounds(70, 280, 100, 30);
    lblCategoria.setForeground(TERRACOTA);
    panelAgregar.add(lblCategoria);

    String[] categorias = {
        "Seleccionar categoría",
        "Postres",
        "Líquidos",
        "Otros"
    };

    JComboBox<String> cmbCategoria = new JComboBox<>(categorias);
    cmbCategoria.setFont(new Font("Arial", Font.PLAIN, 14));
    cmbCategoria.setForeground(CAFE);
    cmbCategoria.setBorder(BorderFactory.createLineBorder(CAFE, 1));
    cmbCategoria.setBounds(70, 310, 250, 30);
    panelAgregar.add(cmbCategoria);

    // Precio
    JLabel lblPrecio = new JLabel("Precio:");
    lblPrecio.setFont(new Font("Arial", Font.BOLD, 14));
    lblPrecio.setBounds(70, 350, 100, 30);
    lblPrecio.setForeground(TERRACOTA);
    panelAgregar.add(lblPrecio);

    JTextField txtPrecio = new JTextField();
    txtPrecio.setFont(new Font("Arial", Font.PLAIN, 14));
    txtPrecio.setForeground(CAFE);
    txtPrecio.setBorder(BorderFactory.createLineBorder(CAFE, 1));
    txtPrecio.setBounds(70, 380, 250, 30);
    panelAgregar.add(txtPrecio);

    // Imagen
    JLabel lblImagen = new JLabel("Imagen:");
    lblImagen.setFont(new Font("Arial", Font.BOLD, 14));
    lblImagen.setBounds(70, 420, 100, 30);
    lblImagen.setForeground(TERRACOTA);
    panelAgregar.add(lblImagen);

    JButton btnImagen = new JButton("Seleccionar Imagen");
    btnImagen.setBackground(TERRACOTA);
    btnImagen.setForeground(Color.WHITE);
    btnImagen.setFont(new Font("Arial", Font.BOLD, 14));
    btnImagen.setBorder(null);
    btnImagen.setBounds(70, 450, 250, 30);
    panelAgregar.add(btnImagen);

    // Espacio para mostrar la imagen
    JLabel lblVistaPrevia = new JLabel("Sin imagen");
    lblVistaPrevia.setHorizontalAlignment(SwingConstants.CENTER);
    lblVistaPrevia.setVerticalAlignment(SwingConstants.CENTER);
    lblVistaPrevia.setForeground(CAFE);
    lblVistaPrevia.setBorder(
        BorderFactory.createLineBorder(CAFE, 1)
    );
    lblVistaPrevia.setBounds(120, 490, 150, 150);
    panelAgregar.add(lblVistaPrevia);

    // Guardar
    JButton btnGuardar = new JButton("Guardar");
    btnGuardar.setBackground(TERRACOTA);
    btnGuardar.setForeground(Color.WHITE);
    btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
    btnGuardar.setBorder(null);
    btnGuardar.setBounds(120, 650, 150, 40);
    panelAgregar.add(btnGuardar);

    // Seleccionar y mostrar imagen
    btnImagen.addActionListener(ex -> {

        JFileChooser selector = new JFileChooser();

        selector.setFileFilter(
            new javax.swing.filechooser.FileNameExtensionFilter(
                "Archivos de imagen",
                "jpg", "jpeg", "png"
            )
        );
        int resultado = selector.showOpenDialog(nuevoProducto);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File imagen = selector.getSelectedFile();
            try {
                ImageIcon icono = new ImageIcon(
                    imagen.getAbsolutePath()
                );
                Image imagenEscalada = icono.getImage().getScaledInstance(
                    lblVistaPrevia.getWidth(),
                    lblVistaPrevia.getHeight(),
                    Image.SCALE_SMOOTH
                );
                lblVistaPrevia.setText("");
                lblVistaPrevia.setIcon(
                    new ImageIcon(imagenEscalada)
                );
            } catch (Exception error) {
                JOptionPane.showMessageDialog(
                    nuevoProducto,
                    "No se pudo cargar la imagen."
                );
            }
        }
    });

    // Guardar producto
    btnGuardar.addActionListener(ex -> {

        if (txtCodigo.getText().isEmpty()
            || txtNombre.getText().isEmpty()
            || txtStock.getText().isEmpty()
            || txtPrecio.getText().isEmpty()
            || cmbCategoria.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(
                nuevoProducto,
                "Por favor complete todos los campos.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        } else {
            try {
                Double precio = Double.parseDouble(txtPrecio.getText());
                int stock = Integer.parseInt(txtStock.getText());

                if (precio < 0) {

                    JOptionPane.showMessageDialog(
                        nuevoProducto,
                        "El precio no puede ser negativo.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                if (stock < 0) {
                    JOptionPane.showMessageDialog(
                        nuevoProducto,
                        "El stock no puede ser negativo.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }
                modelo.addRow(new Object[]{
                    txtCodigo.getText(),
                    txtNombre.getText(),
                    stock,
                    precio,
                    cmbCategoria.getSelectedItem().toString()
                });
                JOptionPane.showMessageDialog(
                    nuevoProducto,
                    "Producto agregado correctamente.",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE
                );
                nuevoProducto.dispose();
            } catch (NumberFormatException error) {
                JOptionPane.showMessageDialog(
                    nuevoProducto,
                    "El precio y el stock deben ser valores numéricos.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE
                );
            }
        }
    });

    nuevoProducto.add(panelAgregar);
    nuevoProducto.setVisible(true);

});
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
