package modelo;
public class Producto {

    private String nombre;
    private String precio;
    private String categoria;

    public Producto(String nombre, String precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }
}
