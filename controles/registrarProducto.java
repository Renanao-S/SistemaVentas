package controles;

import conexion.ConexionBD;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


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
}
