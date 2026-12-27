package vistas;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import controles.registrarUsuario;
import modelo.Usuario;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;

public class VistaLogin extends JFrame {
    private JTextField txtUsuario;
    private JPasswordField txtContraseña;
    //BOTONES
    private JButton btnLogin;
    private JButton btnMostrar;
    //COLORES
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);

    registrarUsuario registrar = new registrarUsuario();
    VistaPublico publico = new VistaPublico();

    public VistaLogin(){
        setTitle("Sistema de Ventas");
        setBounds(110,30,650,480);
        setResizable(false);
        setLocationRelativeTo(null);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ImageIcon img = new ImageIcon("src/logo.jpg");
        setIconImage(img.getImage());

        addWindowListener(new WindowAdapter(){
        public void windowClosing(WindowEvent e){
            dispose();
            publico.setVisible(true);
        }
        });

        JPanel panelLogin = new JPanel();
        panelLogin.setLayout(null);
        panelLogin.setBounds(0, 0, 650, 480);
        panelLogin.setBackground(CREMA);
        
        //TITULO --Sweet Moment-
        JLabel titulo = new JLabel("Bienvenido/a a Sweet Moment!");
        titulo.setBounds(120,20,500,100);
        titulo.setFont(new Font("Serif", Font.BOLD, 30));
        titulo.setForeground(CAFE);
        panelLogin.add(titulo);

        //Fuente general para todos los label
        Font fuenteLabel = new Font("Arial", Font.BOLD, 17);

        //Label usuario
        JLabel lblUsuario = new JLabel("Correo");
        lblUsuario.setBounds(120,100,100,50);
        lblUsuario.setFont(fuenteLabel);
        lblUsuario.setForeground(CAFE);
        panelLogin.add(lblUsuario);

        //TextField usuario
        txtUsuario = new JTextField();
        txtUsuario.setBounds(120,150,400,40);
        txtUsuario.setBorder(BorderFactory.createLineBorder(CAFE,1));
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 16));
        panelLogin.add(txtUsuario);

        //Label contraseña
        JLabel lblContraseña = new JLabel("Contraseña");
        lblContraseña.setBounds(120,200,120,50);
        lblContraseña.setFont(fuenteLabel);
        lblContraseña.setForeground(CAFE);
        panelLogin.add(lblContraseña);

        txtContraseña = new JPasswordField();
        txtContraseña.setBounds(120, 250, 340, 40);
        txtContraseña.setBorder(BorderFactory.createLineBorder(CAFE, 1));
        txtContraseña.setFont(new Font("Arial", Font.PLAIN, 16));
        panelLogin.add(txtContraseña);

        // Botón para mostrar contraseña
        btnMostrar = new JButton("👁");
        btnMostrar.setBounds(470, 250, 50, 40);
        btnMostrar.setBackground(TERRACOTA);
        btnMostrar.setForeground(Color.WHITE);
        btnMostrar.setBorderPainted(false);
        btnMostrar.setFocusPainted(false);
        panelLogin.add(btnMostrar);
        //Botones
        btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setBounds(220,330,200,40);
        btnLogin.setBackground(TERRACOTA);
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setBorderPainted(false);
        panelLogin.add(btnLogin);

        add(panelLogin);

        btnMostrar.addActionListener(e ->{
            if(txtContraseña.getEchoChar() == '\u0000'){
                txtContraseña.setEchoChar('•');
            }else{
                txtContraseña.setEchoChar('\u0000');
            }
        });

        btnLogin.addActionListener(e ->{
            Usuario usuario = registrar.iniciarUsuario(
                txtUsuario.getText(),
            new String(txtContraseña.getPassword()));
            if(usuario != null){
                if(usuario.getCorreo().contains("cafeteria")){
                    if(usuario.getRol().equals("ADMINISTRADOR")){
                    if(usuario.isCambioContrasena() == false){
                        VistaCambiarContra cambiarContra = new VistaCambiarContra(usuario);
                        cambiarContra.setVisible(true);
                        dispose();
                    }else{
                        VistaAdmin vistaAdmin = new VistaAdmin();
                        vistaAdmin.setVisible(true);
                        publico.dispose();
                        dispose();
                    }
                
                    }else if(usuario.getRol().equals("VENDEDOR")){
                        if(usuario.isCambioContrasena() == false){
                            VistaCambiarContra cambiarContra = new VistaCambiarContra(usuario);
                            cambiarContra.setVisible(true);
                            dispose();
                        }else{
                            VistaVendedor vistaVendedor = new VistaVendedor();
                            vistaVendedor.setVisible(true);
                            publico.dispose();
                            dispose();
                        }
                    }
                }
            }else{
                JOptionPane.showMessageDialog(panelLogin, 
                    "Correo o contraseña incorrectas",
                    "Error al iniciar sesión", 
                    JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}
