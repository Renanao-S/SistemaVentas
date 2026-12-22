
package vistas;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.imageio.ImageIO;

import java.awt.*;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

import modelo.Producto;

public class TarjetaProducto extends JPanel {

    private final Color CAFE = new Color(80, 64, 57);
    private final Color CREMA = new Color(255, 249, 239);
    private final Color TERRACOTA = new Color(174, 97, 87);
    private final Color BEIGE = new Color(215, 178, 153);

    public TarjetaProducto(Producto producto) {

        setLayout(new BorderLayout(0, 10));
        setBackground(CREMA);

        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BEIGE, 1),
            new EmptyBorder(12, 12, 12, 12)
        ));

        // IMAGEN
        JLabel etiquetaImagen = new JLabel();
        etiquetaImagen.setHorizontalAlignment(SwingConstants.CENTER);
        etiquetaImagen.setPreferredSize(new Dimension(180, 130));
        etiquetaImagen.setOpaque(true);
        etiquetaImagen.setBackground(new Color(235, 220, 205));

        byte[] imagen = producto.getImagen();

        if (imagen != null && imagen.length > 0) {
            try {
                ImageIcon icono = new ImageIcon(
                    ImageIO.read(new ByteArrayInputStream(imagen))
                );

                Image imagenEscalada = icono.getImage().getScaledInstance(
                    180, 130, Image.SCALE_SMOOTH
                );

                etiquetaImagen.setIcon(new ImageIcon(imagenEscalada));

            } catch (IOException e) {
                etiquetaImagen.setText("Error al cargar imagen");
            }
        } else {
            etiquetaImagen.setText("Sin imagen");
            etiquetaImagen.setForeground(CAFE);
        }

        // INFORMACIÓN
        JPanel informacion = new JPanel();
        informacion.setLayout(new BoxLayout(informacion, BoxLayout.Y_AXIS));
        informacion.setBackground(CREMA);

        JLabel etiquetaNombre = new JLabel(producto.getNombre());
        etiquetaNombre.setFont(new Font("Arial", Font.BOLD, 16));
        etiquetaNombre.setForeground(CAFE);

        JLabel etiquetaDescripcion = new JLabel(
            "<html><body style='width:180px'>"
            + producto.getDescripcion()
            + "</body></html>"
        );
        etiquetaDescripcion.setFont(new Font("Arial", Font.PLAIN, 12));
        etiquetaDescripcion.setForeground(CAFE);

        NumberFormat formatoPrecio = NumberFormat.getCurrencyInstance(
            new Locale("es", "CL")
        );

        JLabel etiquetaPrecio = new JLabel(
            formatoPrecio.format(producto.getPrecio())
        );
        etiquetaPrecio.setFont(new Font("Arial", Font.BOLD, 15));
        etiquetaPrecio.setForeground(TERRACOTA);

        informacion.add(etiquetaNombre);
        informacion.add(Box.createVerticalStrut(6));
        informacion.add(etiquetaDescripcion);
        informacion.add(Box.createVerticalStrut(8));
        informacion.add(etiquetaPrecio);

        add(etiquetaImagen, BorderLayout.CENTER);
        add(informacion, BorderLayout.SOUTH);
    }
}
