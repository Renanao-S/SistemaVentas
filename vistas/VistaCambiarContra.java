
package vistas;

import modelo.Usuario;
import controles.Encriptar;
import controles.registrarUsuario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;

public class VistaCambiarContra extends JFrame {

    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);
    private final Color BLANCO = new Color(255, 249, 239);
    private Usuario usuario;

    registrarUsuario registrarUsuario = new registrarUsuario();

    public VistaCambiarContra(Usuario usuario) {
        this.usuario = usuario;

        setTitle("Sweet Moment - Seguridad");
        setSize(650, 480);
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ImageIcon img = new ImageIcon("src/logo.jpg");
        setIconImage(img.getImage());

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CREMA);

        JPanel panelEncabezado = new JPanel(new BorderLayout());
        panelEncabezado.setBackground(CAFE);
        panelEncabezado.setBorder(
            new EmptyBorder(15, 25, 15, 25)
        );

        JLabel tituloSistema = new JLabel("Sweet Moment");
        tituloSistema.setForeground(BLANCO);
        tituloSistema.setFont(new Font("Serif", Font.BOLD, 25));;

        panelEncabezado.add(tituloSistema, BorderLayout.WEST);

        JPanel panelContenido = new JPanel();
        panelContenido.setLayout(new BoxLayout(panelContenido, BoxLayout.Y_AXIS));
        panelContenido.setBackground(CREMA);
        panelContenido.setBorder(
            new EmptyBorder(25, 55, 20, 55)
        );

        JLabel subtitulo = new JLabel("Actualiza tu contraseña");
        subtitulo.setFont(new Font("Arial", Font.BOLD, 23));
        subtitulo.setForeground(CAFE);
        subtitulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel descripcion = new JLabel(
            "Por seguridad, debes establecer una nueva contraseña antes de continuar."
        );
        descripcion.setFont(new Font("Arial", Font.PLAIN, 14));
        descripcion.setForeground(CAFE);
        descripcion.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Espaciado entre los textos
        panelContenido.add(subtitulo);
        panelContenido.add(Box.createVerticalStrut(8));
        panelContenido.add(descripcion);
        panelContenido.add(Box.createVerticalStrut(25));

        // Primera contraseña
        JPanel panelNueva = new JPanel(new BorderLayout(0, 8));
        panelNueva.setBackground(CREMA);
        panelNueva.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblContraNueva = new JLabel("Nueva contraseña");
        lblContraNueva.setFont(new Font("Arial", Font.BOLD, 12));
        lblContraNueva.setForeground(CAFE);

        JPanel campoNueva = new JPanel(new BorderLayout(5, 0));
        campoNueva.setBackground(CREMA);

        JPasswordField txtContraseñaNueva = new JPasswordField();
        txtContraseñaNueva.setFont(new Font("Arial", Font.PLAIN, 13));
        txtContraseñaNueva.setForeground(CAFE);
        txtContraseñaNueva.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CAFE),
                new EmptyBorder(7, 10, 7, 10)
            )
        );

        JButton btnMostrar = new JButton("👁");
        btnMostrar.setBackground(TERRACOTA);
        btnMostrar.setForeground(BLANCO);
        btnMostrar.setBorderPainted(false);
        btnMostrar.setFocusPainted(false);

        campoNueva.add(txtContraseñaNueva, BorderLayout.CENTER);
        campoNueva.add(btnMostrar, BorderLayout.EAST);

        JLabel ayudaNueva = new JLabel(" ");

        panelNueva.add(lblContraNueva, BorderLayout.NORTH);
        panelNueva.add(campoNueva, BorderLayout.CENTER);
        panelNueva.add(ayudaNueva, BorderLayout.SOUTH);

        // Segunda contraseña
        JPanel panelRepetida = new JPanel(new BorderLayout(0, 8));
        panelRepetida.setBackground(CREMA);
        panelRepetida.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lblContraRepetida = new JLabel("Confirmar contraseña");
        lblContraRepetida.setFont(new Font("Arial", Font.BOLD, 12));
        lblContraRepetida.setForeground(CAFE);

        JPanel campoRepetido = new JPanel(new BorderLayout(5, 0));
        campoRepetido.setBackground(CREMA);

        JPasswordField txtContraseñaRepetida = new JPasswordField();
        txtContraseñaRepetida.setFont(new Font("Arial", Font.PLAIN, 13));
        txtContraseñaRepetida.setForeground(CAFE);
        txtContraseñaRepetida.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CAFE),
                new EmptyBorder(7, 10, 7, 10)
            )
        );

        JButton btnMostrar2 = new JButton("👁");
        btnMostrar2.setBackground(TERRACOTA);
        btnMostrar2.setForeground(BLANCO);
        btnMostrar2.setBorderPainted(false);
        btnMostrar2.setFocusPainted(false);

        campoRepetido.add(txtContraseñaRepetida, BorderLayout.CENTER);
        campoRepetido.add(btnMostrar2, BorderLayout.EAST);

        JLabel ayudaRepetida = new JLabel(" ");

        panelRepetida.add(lblContraRepetida, BorderLayout.NORTH);
        panelRepetida.add(campoRepetido, BorderLayout.CENTER);
        panelRepetida.add(ayudaRepetida, BorderLayout.SOUTH);

        // Agregamos ambos campos al contenido
        panelContenido.add(panelNueva);
        panelContenido.add(Box.createVerticalStrut(18));
        panelContenido.add(panelRepetida);

        // =========================
        // PIE DE VENTANA
        // =========================

        JPanel panelPie = new JPanel(new BorderLayout());
        panelPie.setBackground(CREMA);
        panelPie.setBorder(
            new EmptyBorder(10, 55, 20, 55)
        );

        JButton btnActualizar = new JButton("ACTUALIZAR CONTRASEÑA");
        btnActualizar.setFont(new Font("Arial", Font.BOLD, 12));
        btnActualizar.setForeground(BLANCO);
        btnActualizar.setBackground(TERRACOTA);
        btnActualizar.setFocusPainted(false);
        btnActualizar.setBorderPainted(false);
        btnActualizar.setPreferredSize(new Dimension(0, 40));


        panelPie.add(btnActualizar, BorderLayout.NORTH);


        panel.add(panelEncabezado, BorderLayout.NORTH);
        panel.add(panelContenido, BorderLayout.CENTER);
        panel.add(panelPie, BorderLayout.SOUTH);

        add(panel);

        btnMostrar.addActionListener(e ->{
            if(txtContraseñaNueva.getEchoChar() == '\u0000'){
                txtContraseñaNueva.setEchoChar('•');
            }else{
                txtContraseñaNueva.setEchoChar('\u0000');
            }
        });
        btnMostrar2.addActionListener(e ->{
            if(txtContraseñaRepetida.getEchoChar() == '\u0000'){
                txtContraseñaRepetida.setEchoChar('•');
            }else{
                txtContraseñaRepetida.setEchoChar('\u0000');
            }
        });

        btnActualizar.addActionListener(e ->{
            String contraseña = new String(txtContraseñaNueva.getPassword());
            String contraseña_repetida = new String(txtContraseñaRepetida.getPassword());
            if(contraseña.isEmpty() || contraseña_repetida.isEmpty()){
                JOptionPane.showMessageDialog(panel,"Los campos no pueden quedar vacíos");
            }else{
                if(contraseña.length() < 8){
                    ayudaRepetida.setText(" ");
                    ayudaNueva.setText("La contraseña debe tener al menos 8 caracteres");
                    ayudaNueva.setForeground(Color.RED);
                }else{
                    if(contraseña_repetida.equals(contraseña)){
                        if(registrarUsuario.cambiarContraseña(contraseña, usuario)){
                            ayudaNueva.setText(" ");
                            ayudaRepetida.setText(" ");
                            JOptionPane.showMessageDialog(panel, "Contraseña cambiada con éxito");
                            dispose();
                            if(usuario.getRol().equals("ADMINISTRADOR")){
                                VistaAdmin vistaAdmin = new VistaAdmin();
                                vistaAdmin.setVisible(true);
                            }else{
                                VistaVendedor vistaVendedor = new VistaVendedor();
                                vistaVendedor.setVisible(true);
                            }  
                        }else{
                            ayudaNueva.setText(" ");
                            ayudaRepetida.setText(" ");
                            JOptionPane.showMessageDialog(panel, "No se pudo cambiar la contraseña");
                        }           
                    }else{
                        ayudaNueva.setText(" ");
                        ayudaRepetida.setText("Las contraseñas no coinciden");
                        ayudaRepetida.setForeground(Color.RED);
                    }
                }
            }
        });
    }
}
