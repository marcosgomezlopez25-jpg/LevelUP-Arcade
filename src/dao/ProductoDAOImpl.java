/**
 * @author Marcos Gómez López
 * @version 1.1
 * @since 25/05/2026
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.Categoria;
import model.Productos;
/**
 * El DAO de productos se encarga de gestionar todas las opereaciones CRUD de la tabla productos
 * Incluye las operaciones:
 * Listar productos
 * Agregar productos
 * Eliminar productos
 * Actualizar prodcutos
 */
public class ProductoDAOImpl implements ProductoDAO {
	/**
	 * @return lista de los productos almacenados en la base de datos
	 */
	@Override 
	public List<Productos> getProductos(){
		List<Productos> lista= new ArrayList<>();
		String sql= "SELECT p.id_producto, p.nombre, p.descripcion, p.precio, p.stock, p.categoria_id_categoria, p.proveedores_id_proveedor, c.nombre AS categoria, pr.nombre_empresa AS proveedor FROM productos p JOIN categoria c ON p.categoria_id_categoria = c.id_categoria JOIN proveedores pr ON p.proveedores_id_proveedor = pr.id_proveedor;";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			Statement stmt= conexion.createStatement();
			ResultSet rs= stmt.executeQuery(sql);
			while(rs.next()){
				Productos p= new Productos(rs.getInt("id_producto"), rs.getString("nombre"), rs.getString("descripcion"), rs.getDouble("precio"), rs.getInt("stock"), rs.getString("categoria"), rs.getString("proveedor"));
				lista.add(p);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}
	/**
	 * Inserta un nuevo producto
	 * @param  Objeto Producto con los datos del INSERT
	 */
	public void addProducto(Productos producto) {
		String sql= "INSERT INTO productos (nombre, descripcion, precio, stock, categoria_id_categoria, proveedores_id_proveedor) VALUES(?,?,?,?,?,?)";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setString(1, producto.getNombre());
			ps.setString(2, producto.getDescripcion());
			ps.setDouble(3, producto.getPrecio());
			ps.setInt(4, producto.getStock());
			ps.setInt(5, producto.getCategoria_id_categoria());
			ps.setInt(6, producto.getProveedores_id_proveedor());
			ps.executeUpdate();
			System.out.println("Producto añadido correctamente");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * Elimina un producto de la base de datos por su ID
	 * @param id_producto Identificador del producto que se va a eliminar
	 */
	public void eliminarProducto(int id_producto) {
		String sql= "DELETE FROM productos WHERE id_producto=?";
		try {
			Connection conexion=DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setInt(1, id_producto);
			int filas=ps.executeUpdate();
			if(filas>0) {
				System.out.println("Producto eliminado correctamente");
			}else {
				System.out.println("El producto no se ha podido eliminar");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	

	/**
	 * Busca un producto en la base de datos por su ID
	 * @param id_producto identificador del producto
	 * @return objeto Producto si existe y null si no existe
	 */
	
	public Productos productoID(int id_producto) {
		Productos producto= null;
		String sql= "SELECT * FROM productos WHERE id_producto=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setInt(1, id_producto);
			ResultSet rs= ps.executeQuery();
			if(rs.next()) {
				producto= new Productos(rs.getInt("id_producto"), rs.getString("nombre"), rs.getString("descripcion"), rs.getDouble("precio"), rs.getInt("stock"), rs.getInt("categoria_id_categoria"), rs.getInt("proveedores_id_proveedor"));
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return producto;
	}
	/**
	 * Actualiza los datos de un producto por su id
	 * @param Objeto Producto con los nuevos datos
	 */
	public void actualizarProducto(Productos producto) {
		String sql= "UPDATE productos SET nombre=?, descripcion=?, precio=?, stock=?, categoria_id_categoria=?, proveedores_id_proveedor=? WHERE id_producto=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setString(1, producto.getNombre());
			ps.setString(2, producto.getDescripcion());
			ps.setDouble(3, producto.getPrecio());
			ps.setInt(4, producto.getStock());
			ps.setInt(5, producto.getCategoria_id_categoria());
			ps.setInt(6, producto.getProveedores_id_proveedor());
			ps.setInt(7, producto.getId_producto());
			int filas= ps.executeUpdate();
			if(filas>0) {
				System.out.println("Producto actualizado correctamente");
			}else {
				System.out.println("El producto no ha sido actualizado");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
}
