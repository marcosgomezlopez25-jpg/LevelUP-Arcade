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

import model.Productos;
import model.Proveedores;
/**
 * El DAO de proveedores se encarga de gestionar todas las opereaciones CRUD de la tabla proveedores
 * Incluye las operaciones:
 * Listar proveedores
 * Agregar proveedores
 * Eliminar proveedores
 * Actualizar proveedores
 */
public class ProveedoresDAOImpl implements ProveedoresDAO {
	/**
	 * @return lista de los proveedores almacenados en la base de datos
	 */
	public List<Proveedores> getProveedores(){
		List<Proveedores> lista= new ArrayList<>();
		String sql= "SELECT * FROM proveedores";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			Statement stmt= conexion.createStatement();
			ResultSet rs= stmt.executeQuery(sql);
			while(rs.next()) {
				Proveedores p= new Proveedores(rs.getInt(1), rs.getString("nombre_empresa"), rs.getString("email"));
				lista.add(p);
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return lista;
	}
	/**
	 * Inserta un nuevo proveedor
	 * @param  Objeto Proveedor con los datos del INSERT
	 */
	public void addProveedores(Proveedores proveedor) {
		String sql="INSERT INTO proveedores(nombre_empresa, email) VALUES (?,?)";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setString(1, proveedor.getNombre_empresa());
			ps.setString(2, proveedor.getEmail());
			ps.executeUpdate();
			System.out.println("Proveedor añadido correctamente");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * Elimina un proveedor de la base de datos por su ID
	 * @param id-proveedor Identificador del proveedor que se va a eliminar
	 */
	public void eliminarProveedor(int id_proveedor) {
		String sql= "DELETE FROM proveedor WHERE id_proveedor=?";
		try {
			Connection conexion=DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setInt(1, id_proveedor);
			int filas=ps.executeUpdate();
			if(filas>0) {
				System.out.println("Proveedor eliminado correctamente");
			}else {
				System.out.println("El proveedor no se ha podido eliminar");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * Busca un proveedor en la base de datos por su ID
	 * @param id_proveedor identificador del proveedor
	 * @return objeto Proveedor si existe y null si no existe
	 */
	public Proveedores proveedorID(int id_proveedor) {
		Proveedores proveedor= null;
		String sql= "SELECT * FROM proveedores WHERE id_proveedor=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setInt(1, id_proveedor);
			ResultSet rs= ps.executeQuery();
			if(rs.next()) {
				proveedor= new Proveedores(rs.getInt("id_proveedor"), rs.getString("nombre_empresa"), rs.getString("email"));
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return proveedor;
	}
	/**
	 * Actualiza los datos de un proveedor por su id
	 * @param Objeto Proveedor con los nuevos datos
	 */
	public void actualizarProveedor(Proveedores proveedor) {
		String sql= "UPDATE proveedores SET nombre_empresa=?, email=? WHERE id_proveedor=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setString(1, proveedor.getNombre_empresa());
			ps.setString(2, proveedor.getEmail());
			ps.setInt(3, proveedor.getId_proveedor());
			int filas= ps.executeUpdate();
			if(filas>0) {
				System.out.println("Proveedor actualizado correctamente");
			}else {
				System.out.println("El proveedor no ha sido actualizado");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
}
