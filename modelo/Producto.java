package modelo;
public class Producto {

    private String codigo;
    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;
    private String categoria;
    private byte[] imagen;
    private String estado;

    public Producto(String codigo, String nombre, String descripcion, double precio, int stock, String categoria, byte[] imagen, String estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.imagen = imagen;
        this.estado = estado;
    }

    public String getCodigo(){
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDescripcion(){
        return descripcion;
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

    public String getEstado(){
        return estado;
    }
}
