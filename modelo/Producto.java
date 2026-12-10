package modelo;
public class Producto {

    private String nombre;
    private double precio;
    private int stock;
    private String categoria;
    private byte[] imagen;

    public Producto(String nombre, double precio, int stock, String categoria, byte[] imagen) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.imagen = imagen;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public byte[] getImagen() {
        return imagen;
    }

    public String getCategoria() {
        return categoria;
    }
}
