package modelo;
public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    private int stock;
    private String categoria;
    private byte[] imagen;
    private Boolean estado;

    public Producto(String codigo, String nombre, double precio, int stock, String categoria, byte[] imagen, boolean estado) {
        this.codigo = codigo;
        this.nombre = nombre;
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

    public boolean getEstado(){
        return estado;
    }
}
