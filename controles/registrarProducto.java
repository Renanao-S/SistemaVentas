package controles;

import conexion.ConexionBD;
import modelo.Producto;
import modelo.Usuario;

import java.lang.reflect.Array;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


public class registrarProducto {

    public boolean agregarProducto(Producto producto){
        String sql = "INSERT INTO productos (codigo_producto, nombre, descripcion, precio, stock, categoria, imagen, estado)" 
                        + "VALUES(?,?,?,?,?,?,?,?)";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                sentencia.setString(1, producto.getCodigo());
                sentencia.setString(2,producto.getNombre());
                sentencia.setString(3, producto.getDescripcion());
                sentencia.setDouble(4, producto.getPrecio());
                sentencia.setInt(5, producto.getStock());
                sentencia.setString(6, producto.getCategoria());
                sentencia.setBytes(7, producto.getImagen());
                sentencia.setString(8, producto.getEstado());
                return sentencia.executeUpdate() > 0;

        }catch(SQLException e){
                System.out.println("No se pudo agregar el producto" + e.getMessage());
                return false;
        
        }
    }
    public ArrayList<Producto> listarProducto(){
        String sql = "SELECT * FROM productos ORDER BY id_producto DESC";
        ArrayList<Producto> productos = new ArrayList<>();
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement statement = conexion.prepareStatement(sql);
            ResultSet resultado = statement.executeQuery()) {
            
            while (resultado.next()) {
                Producto producto = new Producto(
                    resultado.getString("codigo_producto"),
                    resultado.getString("nombre"),
                    resultado.getString("descripcion"),
                    resultado.getDouble("precio"),
                    resultado.getInt("stock"),
                    resultado.getString("categoria"),
                    resultado.getBytes("imagen"),
                    resultado.getString("estado")
                );
                productos.add(producto);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
        return productos;
    } 
    public boolean eliminarProducto(String codigo){
        String sql = "DELETE FROM productos WHERE codigo_producto = ?";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                sentencia.setString(1, codigo);
                return sentencia.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println("El producto no se pudo eliminar" + e.getMessage());
            return false;
        }
    }
    public boolean modificarProducto(String codigoAnterior, Producto producto){
        String sql = "UPDATE productos SET codigo_producto = ?, nombre = ?, " 
                       + "descripcion = ?, precio = ?, stock = ?," 
                       + "categoria = ?, imagen = ?, estado = ? WHERE codigo_producto = ?";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                sentencia.setString(1, producto.getCodigo());
                sentencia.setString(2, producto.getNombre());
                sentencia.setString(3, producto.getDescripcion());
                sentencia.setDouble(4, producto.getPrecio());
                sentencia.setInt(5, producto.getStock());
                sentencia.setString(6, producto.getCategoria());
                sentencia.setBytes(7, producto.getImagen());
                sentencia.setString(8, producto.getEstado());
                sentencia.setString(9, codigoAnterior);          
                return sentencia.executeUpdate() > 0;
        }catch(SQLException e){
            System.out.println("El producto no se ha podido modificar" + e.getMessage());
            return false;
        }
    }
    public byte[] obtenerImagen(String codigo) {
    String sql = "SELECT imagen FROM productos WHERE codigo_producto = ?";
    try (Connection conexion = ConexionBD.conectar();
         PreparedStatement sentencia = conexion.prepareStatement(sql)) {
        sentencia.setString(1, codigo);
        try (ResultSet resultado = sentencia.executeQuery()) {
            if (resultado.next()) {
                return resultado.getBytes("imagen");
            }
        }
    } catch (SQLException e) {
        System.out.println("No se pudo obtener la imagen: " + e.getMessage());
    }
        return null;
    }

    public ArrayList<Producto> buscarProducto(String codigo){
        ArrayList<Producto> productos = new ArrayList<>();
        String sql = "SELECT * FROM productos WHERE nombre LIKE ? or categoria LIKE ?";
        try(Connection conexion = ConexionBD.conectar();
            PreparedStatement sentencia = conexion.prepareStatement(sql)){
                sentencia.setString(1, "%" + codigo + "%");
                sentencia.setString(2, "%" + codigo + "%");

                ResultSet resultado = sentencia.executeQuery();
                while(resultado.next()){
                    Producto producto = new Producto(
                        resultado.getString("codigo_producto"),
                        resultado.getString("nombre"),
                        resultado.getString("descripcion"),
                        resultado.getDouble("precio"),
                        resultado.getInt("stock"),
                        resultado.getString("categoria"),
                        resultado.getBytes("imagen"),
                        resultado.getString("estado")
                    );
                    productos.add(producto);
                }                     
                return productos;
            }catch(SQLException e){
                System.out.println("Error al buscar el usuario " + e.getMessage());
            }
            return productos;
    }
}
