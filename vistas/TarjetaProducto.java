
package vistas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TarjetaProducto extends JPanel {

    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(255, 249, 239);
    private final Color TERRACOTA = new Color(174, 97, 87);

    public TarjetaProducto(String nombre, Double precio) {

        setLayout(new BorderLayout(0, 10));
        setBackground(CREMA);

        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(215, 178, 153), 1
            ),
            new EmptyBorder(12, 12, 12, 12)
        ));

        // Fotografía (temporalmente un espacio de prueba)
        JLabel imagen = new JLabel("Imagen del producto");
        imagen.setHorizontalAlignment(SwingConstants.CENTER);
        imagen.setPreferredSize(new Dimension(180, 130));
        imagen.setOpaque(true);
        imagen.setBackground(new Color(235, 220, 205));

        // Información del producto
        JPanel informacion = new JPanel();
        informacion.setLayout(new BoxLayout(
            informacion, BoxLayout.Y_AXIS
        ));
        informacion.setBackground(CREMA);

        JLabel etiquetaNombre = new JLabel(nombre);
        etiquetaNombre.setFont(
            new Font("Arial", Font.BOLD, 16)
        );
        etiquetaNombre.setForeground(CAFE);

        JLabel etiquetaPrecio = new JLabel("$" + String.format("%.2f", precio));
        etiquetaPrecio.setFont(
            new Font("Arial", Font.BOLD, 15)
        );
        etiquetaPrecio.setForeground(TERRACOTA);

        informacion.add(etiquetaNombre);
        informacion.add(Box.createVerticalStrut(6));
        informacion.add(etiquetaPrecio);

        add(imagen, BorderLayout.CENTER);
        add(informacion, BorderLayout.SOUTH);
    }
}
