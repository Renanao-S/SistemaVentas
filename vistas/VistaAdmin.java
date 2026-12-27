package vistas;

import java.awt.Color;
import java.awt.Font;
import modelo.Usuario;
import controles.registrarUsuario;
import controles.registrarProducto;
import controles.Encriptar;
import modelo.Producto;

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
import java.awt.Image;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;

public class VistaAdmin extends JFrame {
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);
    private DefaultTableModel modeloUsuario;
    private DefaultTableModel modeloProducto;

        VistaPublico vistaPublico = new VistaPublico();
        public VistaAdmin() {
        setTitle("Administrador");
        setSize(1200, 750);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ImageIcon img = new ImageIcon("src/logo.jpg");
        setIconImage(img.getImage());

        setLayout(new BorderLayout());

        // Encabezado
        add(crearEncabezado(), BorderLayout.NORTH);

        // Pestañas
        JTabbedPane pestañas = new JTabbedPane();
        pestañas.setBackground(CAFE);
        pestañas.setForeground(Color.WHITE);
        pestañas.setOpaque(true);

        pestañas.addTab("Usuarios", crearPanelUsuario());
        pestañas.addTab("Productos", crearPanelProductos());



        add(pestañas, BorderLayout.CENTER);
    }
    private JPanel crearEncabezado() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CAFE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));

        JLabel lblTitulo = new JLabel("Sweet Moment");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
        lblTitulo.setForeground(CREMA);

        JButton btnSalir = new JButton("Cerrar Sesión");
        btnSalir.setFont(new Font("Arial", Font.PLAIN, 15));
        btnSalir.setForeground(CREMA);
        btnSalir.setBackground(CAFE);
        btnSalir.setBorderPainted(false);
        btnSalir.setFocusPainted(false);

        btnSalir.addActionListener(e -> {
            vistaPublico.setVisible(true);
            dispose();
        });

        panel.add(lblTitulo, BorderLayout.WEST);
        panel.add(btnSalir, BorderLayout.EAST);

        return panel;
    }  

    //instancia universal al CRUD de usuarios
    registrarUsuario registrarUsuario = new registrarUsuario();
    //CRUD para productos
    registrarProducto registrarProducto = new registrarProducto();

    public void cargarUsuarios(){
        modeloUsuario.setRowCount(0);
        registrarUsuario registrarUsuario= new registrarUsuario();
        ArrayList<Usuario> usuarios = registrarUsuario.listarUsuario();
        for(  Usuario usuario : usuarios){
            modeloUsuario.addRow(new Object[]{
                usuario.getRut(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getCorreo(),
                usuario.getRol(),
                usuario.getEstado()
            });
        }
    }
     public void cargarProductos(){
        modeloProducto.setRowCount(0);
        ArrayList<Producto> productos = registrarProducto.listarProducto();
        for(  Producto producto : productos){
            modeloProducto.addRow(new Object[]{
                producto.getCodigo(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getStock(),
                producto.getPrecio(),
                producto.getCategoria(),
                producto.getEstado()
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

    modeloUsuario = new DefaultTableModel(columnas, 0);

    // Crear tabla
    JTable tablaUsuario = new JTable(modeloUsuario);
    tablaUsuario.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
        setHorizontalAlignment(SwingConstants.CENTER);
    }});
    tablaUsuario.setDefaultEditor(Object.class, null);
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
    tablaUsuario.getTableHeader().setBorder(BorderFactory.createLineBorder(CAFE, 1));
    tablaUsuario.getTableHeader().setPreferredSize(new Dimension(0,40));
    tablaUsuario.getTableHeader().setForeground(Color.WHITE);
    tablaUsuario.getTableHeader().setFont(new Font("Serif", Font.BOLD, 13));
    tablaUsuario.getTableHeader().setReorderingAllowed(false);

    // Panel que contiene la tabla
    JScrollPane scrollTabla = new JScrollPane(tablaUsuario);
    scrollTabla.setPreferredSize(new Dimension(1000, 500));
    scrollTabla.setBorder(BorderFactory.createLineBorder(CREMA, 1));
    scrollTabla.getViewport().setBackground(CREMA);
    JPanel contenedorTabla = new JPanel(new BorderLayout());
    contenedorTabla.setBackground(CREMA);
    contenedorTabla.add(scrollTabla, BorderLayout.CENTER);
    contenedorTabla.setBorder(
    BorderFactory.createEmptyBorder(15, 20, 15, 20)
    );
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
                        modeloUsuario.removeRow(seleccion);
                    }else{
                        JOptionPane.showMessageDialog(panelUsuarios, "El usuario no se ha podido eliminar");
                    }
                }else{
                    JOptionPane.showMessageDialog(panelUsuarios, "El usuario no se ha podido eliminar");
                }
            }else
                JOptionPane.showMessageDialog(panelUsuarios, "Debe seleccionar una fila existente","Error",JOptionPane.ERROR_MESSAGE);
        });

    
    btnBuscar.addActionListener(e -> {
        String busqueda = JOptionPane.showInputDialog("Buscar Usuario");
        if (busqueda != null && !busqueda.trim().isEmpty()) {
            ArrayList<Usuario> usuarios =
                    registrarUsuario.buscarUsuario(busqueda);
            modeloUsuario.setRowCount(0);
            if (!usuarios.isEmpty()) {
                for (Usuario usuario : usuarios) {
                    modeloUsuario.addRow(new Object[]{
                        usuario.getRut(),
                        usuario.getNombre(),
                        usuario.getApellido(),
                        usuario.getCorreo(),
                        usuario.getRol(),
                        usuario.getEstado()
                    });
                }
            } else {
                cargarUsuarios();
                JOptionPane.showMessageDialog(panelUsuarios,"Usuarios no encontrados");
            }
        }
    });

    
    btnModificar.addActionListener(e -> {
        int seleccion = tablaUsuario.getSelectedRow();
        if (seleccion >= 0) {
            String codigo_anterior = modeloUsuario.getValueAt(seleccion, 0).toString();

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
                "Selecciona un rol",
                "ADMINISTRADOR",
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

            txtRut.setText(modeloUsuario.getValueAt(seleccion, 0).toString());
            txtNombre.setText(modeloUsuario.getValueAt(seleccion, 1).toString());
            txtApellido.setText(modeloUsuario.getValueAt(seleccion, 2).toString());
            txtCorreo.setText(modeloUsuario.getValueAt(seleccion, 3).toString());
            cmbRol.setSelectedItem(modeloUsuario.getValueAt(seleccion, 4));
            isActivo.setSelected(
                modeloUsuario.getValueAt(seleccion, 5).toString().equals("ACTIVO")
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
                    estado,
                    false
                );
                if (registrarUsuario.modificarUsuario(codigo_anterior, usuario)) {
                    // Actualizar la tabla
                    modeloUsuario.setValueAt(usuario.getRut(), seleccion, 0);
                    modeloUsuario.setValueAt(usuario.getNombre(), seleccion, 1);
                    modeloUsuario.setValueAt(usuario.getApellido(), seleccion, 2);
                    modeloUsuario.setValueAt(usuario.getCorreo(), seleccion, 3);
                    modeloUsuario.setValueAt(usuario.getRol(), seleccion, 4);
                    modeloUsuario.setValueAt(usuario.getEstado(), seleccion, 5);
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
        String[]  roles = {"Seleccionar rol","ADMINISTRADOR","VENDEDOR"};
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
                    "ACTIVO", // estado por defecto,
                    false
                );  
                boolean exito = registrarUsuario.guardarUsuario(usuario);
                if(exito){
                    JOptionPane.showMessageDialog(nuevoUsuario,"Usuario aregado correctamente");
                    modeloUsuario.addRow(new Object[]{
                    usuario.getRut(),
                    usuario.getNombre(),
                    usuario.getApellido(),
                    usuario.getCorreo(),
                    usuario.getRol(),
                    usuario.getEstado()});
                    cargarUsuarios();
                    nuevoUsuario.dispose();
                }else{
                    JOptionPane.showMessageDialog(nuevoUsuario, "Error al agregar usuario","Error",JOptionPane.ERROR_MESSAGE);
                }        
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
            String[] columnas = {"Código", "Nombre","Descripción","Stock","Precio","Categoría","Estado"};

            modeloProducto = new DefaultTableModel(columnas, 0);

            // Crear tabla
            JTable tablaProducto = new JTable(modeloProducto);
            tablaProducto.setDefaultRenderer(Object.class, new DefaultTableCellRenderer(){{
                setHorizontalAlignment(SwingConstants.CENTER);
            }});
            tablaProducto.setDefaultEditor(Object.class, null);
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
            JPanel contenedorTabla = new JPanel(new BorderLayout());
            contenedorTabla.setBackground(CREMA);
            contenedorTabla.add(scrollTabla, BorderLayout.CENTER);
            contenedorTabla.setBorder(
            BorderFactory.createEmptyBorder(15, 20, 15, 20)
            );

            cargarProductos();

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
                boton.setPreferredSize(new Dimension(130, 40));
                panelBotones.add(boton);
            }

            JPanel panelCentral = new JPanel();
            panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
            panelCentral.setBackground(CREMA);

            contenedorTabla.setAlignmentX(Component.CENTER_ALIGNMENT);

            panelCentral.add(contenedorTabla);
            panelCentral.add(panelBotones);

            panelProductos.add(panelCentral, BorderLayout.CENTER);
            //Eliminar producto
            btnEliminar.addActionListener(ex ->{
            int seleccion = tablaProducto.getSelectedRow();
            if(seleccion >= 0){
                int respuesta = JOptionPane.showConfirmDialog(panelProductos, "¿Desea eliminar el producto?","Eliminar",JOptionPane.YES_NO_OPTION);
                if(respuesta == 0){
                    String codigoProducto = tablaProducto.getValueAt(seleccion, 0).toString();
                    if(registrarProducto.eliminarProducto(codigoProducto)){
                        JOptionPane.showMessageDialog(panelProductos, "Producto eliminado con éxito","Éxito",JOptionPane.INFORMATION_MESSAGE);
                        modeloProducto.removeRow(seleccion);
                    }else{
                        JOptionPane.showMessageDialog(panelProductos, "El producto no se ha podido eliminar");
                    }
                }else{
                    JOptionPane.showMessageDialog(panelProductos, "El producto no se ha podido eliminar");
                }
            }else
                JOptionPane.showMessageDialog(panelProductos, "Debe seleccionar una fila existente","Error",JOptionPane.ERROR_MESSAGE);
            });
            //Botón para buscar según nombre o categoría
            btnBuscar.addActionListener(e ->{
                String busqueda = JOptionPane.showInputDialog("Buscar Producto").trim();
                if(busqueda != null && !busqueda.trim().isEmpty()){
                    ArrayList<Producto> productos = registrarProducto.buscarProducto(busqueda);
                    modeloProducto.setRowCount(0);
                    for(Producto producto : productos){
                        if(!productos.isEmpty()){
                        modeloProducto.addRow(new Object[]{
                            producto.getCodigo(),
                            producto.getNombre(),
                            producto.getDescripcion(),
                            producto.getStock(),
                            producto.getPrecio(),
                            producto.getCategoria(),
                            producto.getEstado()
                        });
                    }else{
                        cargarUsuarios();
                        JOptionPane.showMessageDialog(panelProductos, "Productos no encontrado");
                    }
                }
                    }
                });
            //Botoón para modificar los datos del producto
            btnModificar.addActionListener(e ->{
                int seleccion = tablaProducto.getSelectedRow();
                if (seleccion >= 0) {
                String codigo = modeloProducto.getValueAt(seleccion, 0).toString();
                JFrame nuevoProducto = new JFrame("Modificar Producto");
                nuevoProducto.setSize(400, 850);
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

                JLabel lblDescripcion = new JLabel("Descripción:");
                lblDescripcion.setFont(new Font("Arial",Font.BOLD,14));
                lblDescripcion.setBounds(70,210,100,30);
                lblDescripcion.setForeground(TERRACOTA);
                panelAgregar.add(lblDescripcion);
                JTextField txtDescripcion = new JTextField(3);
                txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 14));
                txtDescripcion.setForeground(CAFE);
                txtDescripcion.setBorder(BorderFactory.createLineBorder(CAFE, 1));
                txtDescripcion.setBounds(70, 240, 250, 30);
                panelAgregar.add(txtDescripcion);

                // Stock
                JLabel lblStock = new JLabel("Stock:");
                lblStock.setFont(new Font("Arial", Font.BOLD, 14));
                lblStock.setBounds(70, 280, 100, 30);
                lblStock.setForeground(TERRACOTA);
                panelAgregar.add(lblStock);

                JTextField txtStock = new JTextField();
                txtStock.setFont(new Font("Arial", Font.PLAIN, 14));
                txtStock.setForeground(CAFE);
                txtStock.setBorder(BorderFactory.createLineBorder(CAFE, 1));
                txtStock.setBounds(70, 310, 250, 30);
                panelAgregar.add(txtStock);

                // Categoría
                JLabel lblCategoria = new JLabel("Categoría:");
                lblCategoria.setFont(new Font("Arial", Font.BOLD, 14));
                lblCategoria.setBounds(70, 340, 100, 30);
                lblCategoria.setForeground(TERRACOTA);
                panelAgregar.add(lblCategoria);

                String[] categorias = {
                    "Seleccionar categoría",
                    "Cafés",
                    "Postres",
                    "Bebidas",
                    "Salados",
                    "Otros"
                };

                JComboBox<String> cmbCategoria = new JComboBox<>(categorias);
                cmbCategoria.setFont(new Font("Arial", Font.PLAIN, 14));
                cmbCategoria.setForeground(CAFE);
                cmbCategoria.setBorder(BorderFactory.createLineBorder(CAFE, 1));
                cmbCategoria.setBounds(70, 370, 250, 30);
                panelAgregar.add(cmbCategoria);

                // Precio
                JLabel lblPrecio = new JLabel("Precio:");
                lblPrecio.setFont(new Font("Arial", Font.BOLD, 14));
                lblPrecio.setBounds(70, 410, 100, 30);
                lblPrecio.setForeground(TERRACOTA);
                panelAgregar.add(lblPrecio);

                JTextField txtPrecio = new JTextField();
                txtPrecio.setFont(new Font("Arial", Font.PLAIN, 14));
                txtPrecio.setForeground(CAFE);
                txtPrecio.setBorder(BorderFactory.createLineBorder(CAFE, 1));
                txtPrecio.setBounds(70, 440, 250, 30);
                panelAgregar.add(txtPrecio);

                // Imagen

                JButton btnImagen = new JButton("Seleccionar Imagen");
                btnImagen.setBackground(TERRACOTA);
                btnImagen.setForeground(Color.WHITE);
                btnImagen.setFont(new Font("Arial", Font.BOLD, 14));
                btnImagen.setBorder(null);
                btnImagen.setBounds(70, 490, 250, 30);
                panelAgregar.add(btnImagen);

                // Espacio para mostrar la imagen
                JLabel lblVistaPrevia = new JLabel("Sin imagen");
                lblVistaPrevia.setHorizontalAlignment(SwingConstants.CENTER);
                lblVistaPrevia.setVerticalAlignment(SwingConstants.CENTER);
                lblVistaPrevia.setForeground(CAFE);
                lblVistaPrevia.setBorder(
                    BorderFactory.createLineBorder(CAFE, 1)
                );
                lblVistaPrevia.setBounds(120, 530, 150, 150);
                panelAgregar.add(lblVistaPrevia);

                JCheckBox isActivo = new JCheckBox("Activo");
                isActivo.setForeground(TERRACOTA);
                isActivo.setBounds(70,690,250,30);
                isActivo.setFont(new Font("Arial", Font.BOLD, 14));
                isActivo.setBackground(CREMA);
                panelAgregar.add(isActivo);

                // Guardar
                JButton btnGuardar = new JButton("Guardar");
                btnGuardar.setBackground(CAFE);
                btnGuardar.setForeground(Color.WHITE);
                btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
                btnGuardar.setBorder(null);
                btnGuardar.setBounds(120, 730, 150, 40);
                panelAgregar.add(btnGuardar);
                byte[][] imagenSeleccionada = {null};
                // Recuperar imagenes
                byte[] imagenActual = registrarProducto.obtenerImagen(codigo);
                
                nuevoProducto.add(panelAgregar);
                nuevoProducto.setVisible(true);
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
                        imagenSeleccionada[0] = Files.readAllBytes(imagen.toPath());

                        ImageIcon icono = new ImageIcon(imagen.getAbsolutePath());

                        Image imagenEscalada = icono.getImage().getScaledInstance(
                            lblVistaPrevia.getWidth(),
                            lblVistaPrevia.getHeight(),
                            Image.SCALE_SMOOTH
                        );

                        lblVistaPrevia.setText("");
                        lblVistaPrevia.setIcon(new ImageIcon(imagenEscalada));

                    } catch (Exception error) {
                        JOptionPane.showMessageDialog(
                            nuevoProducto,
                            "No se pudo cargar la imagen."
                        );
                    }
                }
                });
                txtCodigo.setText(modeloProducto.getValueAt(seleccion, 0).toString());
                txtNombre.setText(modeloProducto.getValueAt(seleccion, 1).toString());
                txtDescripcion.setText(modeloProducto.getValueAt(seleccion, 2).toString());
                txtStock.setText(modeloProducto.getValueAt(seleccion, 3).toString());
                txtPrecio.setText(modeloProducto.getValueAt(seleccion, 4).toString());
                cmbCategoria.setSelectedItem(modeloProducto.getValueAt(seleccion, 5));
                imagenSeleccionada[0] = imagenActual;
                if (imagenActual != null) {
                    ImageIcon icono = new ImageIcon(imagenActual);

                    Image imagenEscalada = icono.getImage().getScaledInstance(
                        150,
                        150,
                        Image.SCALE_SMOOTH
                    );

                    lblVistaPrevia.setText("");
                    lblVistaPrevia.setIcon(new ImageIcon(imagenEscalada));
                }
                isActivo.setSelected(modeloProducto.getValueAt(seleccion, 6).toString().equals("ACTIVO"));
                //Guardar la modificacion del producto
                btnGuardar.addActionListener(ex -> {
                    String estado;
                    if (isActivo.isSelected()) {
                        estado = "ACTIVO";
                    } else {
                        estado = "INACTIVO";
                    }
                    int stock = Integer.parseInt(txtStock.getText());
                    Double precio = Double.parseDouble(txtPrecio.getText());
                    Producto producto = new Producto(
                        txtCodigo.getText(),
                        txtNombre.getText(),
                        txtDescripcion.getText(),
                        precio,
                        stock,
                        cmbCategoria.getSelectedItem().toString(),
                        imagenSeleccionada[0],
                        estado

                    );
                    if (registrarProducto.modificarProducto(codigo, producto)) {
                        // Actualizar la tabla
                        modeloProducto.setValueAt(producto.getCodigo(),seleccion,0);
                        modeloProducto.setValueAt(producto.getNombre(),seleccion,1);
                        modeloProducto.setValueAt(producto.getDescripcion(),seleccion,2);
                        modeloProducto.setValueAt(producto.getPrecio(), seleccion, 4);
                        modeloProducto.setValueAt(producto.getStock(),seleccion,3);
                        modeloProducto.setValueAt(producto.getCategoria(), seleccion, 5);
                        modeloProducto.setValueAt(producto.getEstado(), seleccion, 6);
                        JOptionPane.showMessageDialog(nuevoProducto,"Producto modificado correctamente");
                        nuevoProducto.dispose();
                    } else {
                        JOptionPane.showMessageDialog(nuevoProducto,"El producto no se pudo modificar","Error",JOptionPane.ERROR_MESSAGE);
                    }
                });

            // 6. Agregar el panel y mostrar la ventana
            nuevoProducto.add(panelAgregar);
            nuevoProducto.setVisible(true);
                } else {
                     JOptionPane.showMessageDialog(
                        null,
                        "Debe escoger una fila existente",
                        "Fila inválida",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            });

            //Lógica para agregar, eliminar y modificar productos se implementará aquí
            btnAgregar.addActionListener(e -> {
                 // Ventana para agregar producto
                JFrame nuevoProducto = new JFrame("Agregar Producto");
                nuevoProducto.setSize(400, 800);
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

                JLabel lblDescripcion = new JLabel("Descripción:");
                lblDescripcion.setFont(new Font("Arial",Font.BOLD,14));
                lblDescripcion.setBounds(70,210,100,30);
                lblDescripcion.setForeground(TERRACOTA);
                panelAgregar.add(lblDescripcion);
                JTextField txtDescripcion = new JTextField(3);
                txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 14));
                txtDescripcion.setForeground(CAFE);
                txtDescripcion.setBorder(BorderFactory.createLineBorder(CAFE, 1));
                txtDescripcion.setBounds(70, 240, 250, 30);
                panelAgregar.add(txtDescripcion);

                // Stock
                JLabel lblStock = new JLabel("Stock:");
                lblStock.setFont(new Font("Arial", Font.BOLD, 14));
                lblStock.setBounds(70, 280, 100, 30);
                lblStock.setForeground(TERRACOTA);
                panelAgregar.add(lblStock);

                JTextField txtStock = new JTextField();
                txtStock.setFont(new Font("Arial", Font.PLAIN, 14));
                txtStock.setForeground(CAFE);
                txtStock.setBorder(BorderFactory.createLineBorder(CAFE, 1));
                txtStock.setBounds(70, 310, 250, 30);
                panelAgregar.add(txtStock);

                // Categoría
                JLabel lblCategoria = new JLabel("Categoría:");
                lblCategoria.setFont(new Font("Arial", Font.BOLD, 14));
                lblCategoria.setBounds(70, 340, 100, 30);
                lblCategoria.setForeground(TERRACOTA);
                panelAgregar.add(lblCategoria);

                String[] categorias = {
                    "Seleccionar categoría",
                    "Cafés",
                    "Postres",
                    "Bebidas",
                    "Salados",
                    "Otros"
                };

                JComboBox<String> cmbCategoria = new JComboBox<>(categorias);
                cmbCategoria.setFont(new Font("Arial", Font.PLAIN, 14));
                cmbCategoria.setForeground(CAFE);
                cmbCategoria.setBorder(BorderFactory.createLineBorder(CAFE, 1));
                cmbCategoria.setBounds(70, 370, 250, 30);
                panelAgregar.add(cmbCategoria);

                // Precio
                JLabel lblPrecio = new JLabel("Precio:");
                lblPrecio.setFont(new Font("Arial", Font.BOLD, 14));
                lblPrecio.setBounds(70, 410, 100, 30);
                lblPrecio.setForeground(TERRACOTA);
                panelAgregar.add(lblPrecio);

                JTextField txtPrecio = new JTextField();
                txtPrecio.setFont(new Font("Arial", Font.PLAIN, 14));
                txtPrecio.setForeground(CAFE);
                txtPrecio.setBorder(BorderFactory.createLineBorder(CAFE, 1));
                txtPrecio.setBounds(70, 440, 250, 30);
                panelAgregar.add(txtPrecio);

                // Imagen

                JButton btnImagen = new JButton("Seleccionar Imagen");
                btnImagen.setBackground(TERRACOTA);
                btnImagen.setForeground(Color.WHITE);
                btnImagen.setFont(new Font("Arial", Font.BOLD, 14));
                btnImagen.setBorder(null);
                btnImagen.setBounds(70, 490, 250, 30);
                panelAgregar.add(btnImagen);

                // Espacio para mostrar la imagen
                JLabel lblVistaPrevia = new JLabel("Sin imagen");
                lblVistaPrevia.setHorizontalAlignment(SwingConstants.CENTER);
                lblVistaPrevia.setVerticalAlignment(SwingConstants.CENTER);
                lblVistaPrevia.setForeground(CAFE);
                lblVistaPrevia.setBorder(
                    BorderFactory.createLineBorder(CAFE, 1)
                );
                lblVistaPrevia.setBounds(120, 530, 150, 150);
                panelAgregar.add(lblVistaPrevia);

                // Guardar
                JButton btnGuardar = new JButton("Guardar");
                btnGuardar.setBackground(CAFE);
                btnGuardar.setForeground(Color.WHITE);
                btnGuardar.setFont(new Font("Arial", Font.BOLD, 14));
                btnGuardar.setBorder(null);
                btnGuardar.setBounds(120, 690, 150, 40);
                panelAgregar.add(btnGuardar);
                byte[][] imagenSeleccionada = {null};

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
                        imagenSeleccionada[0] = Files.readAllBytes(imagen.toPath());

                        ImageIcon icono = new ImageIcon(imagen.getAbsolutePath());

                        Image imagenEscalada = icono.getImage().getScaledInstance(
                            lblVistaPrevia.getWidth(),
                            lblVistaPrevia.getHeight(),
                            Image.SCALE_SMOOTH
                        );

                        lblVistaPrevia.setText("");
                        lblVistaPrevia.setIcon(new ImageIcon(imagenEscalada));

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
                            Producto producto = new Producto(
                                txtCodigo.getText(),
                                txtNombre.getText(),
                                txtDescripcion.getText(),
                                precio,
                                stock,
                                cmbCategoria.getSelectedItem().toString(),
                                imagenSeleccionada[0],
                                "ACTIVO"
                            );
                            //String[] columnas = {"Código", "Nombre","Descripción","Stock","Precio","Categoría","Estado"};
                            if(registrarProducto.agregarProducto(producto)){
                                modeloProducto.addRow(new Object[]{
                                    producto.getCodigo(),
                                    producto.getNombre(),
                                    producto.getDescripcion(),
                                    producto.getStock(),
                                    producto.getPrecio(),
                                    producto.getCategoria(),
                                    producto.getEstado()
                                });
                                JOptionPane.showMessageDialog(panelAgregar, "Producto añadido éxitosamente");
                                nuevoProducto.dispose();
                                cargarProductos();
                            }else{
                                JOptionPane.showMessageDialog(panelAgregar, "No se pudo añadir el producto","Error al agregar",JOptionPane.ERROR_MESSAGE);
                            }
                            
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
}
