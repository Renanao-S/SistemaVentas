package vistas;


import javax.swing.*;
import javax.swing.border.LineBorder;

import java.awt.*;

public class MetodoPago extends JFrame{
    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(245, 226, 191);
    private final Color TERRACOTA = new Color(174, 97, 87);
    private final Color BLANCO = new Color(255, 249, 239);

    public MetodoPago(){
        setTitle("Pasarela de pago");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1000, 500);
        setResizable(false);
        setLocationRelativeTo(null);
        ImageIcon img = new ImageIcon("src/logo.jpg");
        setIconImage(img.getImage());
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CREMA);

        JPanel encabezado = new JPanel(new GridLayout(2,1));
        encabezado.setBackground(CAFE);
        encabezado.setBorder(
            BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        JLabel lblTitulo = new JLabel("Métodos de pago", SwingConstants.CENTER);
        lblTitulo.setForeground(BLANCO);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 25));

        JLabel lblSubtitulo = new JLabel(
            "Selecciona alguno para seguir con la compra",
            SwingConstants.CENTER
        );
        lblSubtitulo.setForeground(BLANCO);
        lblSubtitulo.setFont(new Font("Arial", Font.PLAIN, 18));

        encabezado.add(lblTitulo);
        encabezado.add(lblSubtitulo);
        JPanel metodosPago = new JPanel(new GridLayout(1,3,20,0));

        metodosPago.setBackground(CREMA);
        metodosPago.setBorder(
            BorderFactory.createEmptyBorder(35, 35, 35, 35)
        );

        JButton btnCredito = new JButton("Crédito"); // -> Boton credito
        btnCredito.setBackground(BLANCO);
        btnCredito.setForeground(CAFE);
        btnCredito.setFocusPainted(false);
        btnCredito.setBorderPainted(false);
        btnCredito.addActionListener(e ->{
            JOptionPane.showMessageDialog(panel, "Compra realizada con éxito","Gracias por su compra",JOptionPane.INFORMATION_MESSAGE);
            dispose();
        });

        JButton btnDebito = new JButton("Débito"); // -> Boton debito
        btnDebito.setBackground(BLANCO);
        btnDebito.setForeground(CAFE);
        btnDebito.setFocusPainted(false);
        btnDebito.setBorderPainted(false);
        btnDebito.addActionListener(e ->{
            JOptionPane.showMessageDialog(panel, "Compra realizada con éxito","Gracias por su compra",JOptionPane.INFORMATION_MESSAGE);
            dispose();
        });
        JButton btnTransferencia = new JButton("Transferencia"); // -> Boton transferencia
        btnTransferencia.setBackground(BLANCO);
        btnTransferencia.setForeground(CAFE);
        btnTransferencia.setFocusPainted(false);
        btnTransferencia.setBorderPainted(false);
        btnTransferencia.addActionListener(e ->{
            JOptionPane.showMessageDialog(panel, "Compra realizada con éxito","Gracias por su compra",JOptionPane.INFORMATION_MESSAGE);
            dispose();
        });
        

        metodosPago.add(btnCredito);
        metodosPago.add(btnDebito);
        metodosPago.add(btnTransferencia);

        btnCredito.setIcon(redimensionarImagen("src/metodos_pago/credit_logo.jpg"));
        btnDebito.setIcon(redimensionarImagen("src/metodos_pago/debito_logo.jpg"));
        btnTransferencia.setIcon(redimensionarImagen("src/metodos_pago/transferencia_logo.jpg"));

        btnCredito.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnCredito.setHorizontalTextPosition(SwingConstants.CENTER);
        btnDebito.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnDebito.setHorizontalTextPosition(SwingConstants.CENTER);
        btnTransferencia.setVerticalTextPosition(SwingConstants.BOTTOM);
        btnTransferencia.setHorizontalTextPosition(SwingConstants.CENTER);  
        btnCredito.setFont(new Font("Arial", Font.BOLD, 18));
        btnDebito.setFont(new Font("Arial", Font.BOLD, 18));
        btnTransferencia.setFont(new Font("Arial", Font.BOLD, 18));

        panel.add(metodosPago, BorderLayout.CENTER);
        panel.add(encabezado, BorderLayout.NORTH);
        
        
        add(panel);
    }
    private ImageIcon redimensionarImagen(String ruta){

        ImageIcon imagen = new ImageIcon(ruta);
        Image imagenEscalada = imagen.getImage().getScaledInstance(
            200,
            200,
            Image.SCALE_SMOOTH
        );
        return new ImageIcon(imagenEscalada);
    }
}
