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

import model.Clientes;
import model.Productos;
/**
 * El DAO de clientes se encarga de gestionar todas las opereaciones CRUD de la tabla clientes
 * Incluye las operaciones:
 * Listar clientes
 * Agregar clientes
 * Eliminar clientes
 * Actualizar clientes
 */
public class ClientesDAOImpl implements ClientesDAO {
	/**
	 * @return lista de los clientes almacenados en la base de datos
	 */
	public List<Clientes> getClientes(){
		List<Clientes> lista= new ArrayList<>();
		String sql= "SELECT * FROM clientes";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			Statement stmt= conexion.createStatement();
			ResultSet rs= stmt.executeQuery(sql);
			while(rs.next()){
				Clientes c= new Clientes(rs.getInt(1), rs.getString("nombre"), rs.getString("dni"), rs.getString("email"));
				lista.add(c);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}
	/**
	 * Inserta un nuevo cliente
	 * @param  Objeto Cliente con los datos del INSERT
	 */
	public void addClientes(Clientes cliente) {
		String sql= "INSERT INTO clientes(nombre, dni, email) VALUES(?,?,?)";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setString(1, cliente.getNombre());
			ps.setString(2, cliente.getDni());
			ps.setString(3, cliente.getEmail());
			ps.executeUpdate();
			System.out.println("Cliente añadido correctamente");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * Elimina un cliente de la base de datos por su ID
	 * @param id_cliente Identificador del cliente que se va a eliminar
	 */
	public void eliminarClientes(int id_cliente) {
		String sql= "DELETE FROM clientes WHERE id_cliente=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setInt(1, id_cliente);
			int filas=ps.executeUpdate();
			if(filas>0) {
				System.out.println("Cliente eliminado correctamente");
			}else {
				System.out.println("El cliente no se ha podido eliminar");
			}
		}catch(Exception e) {
			e.printStackTrace();
		} 
	}
	/**
	 * Busca un cliente en la base de datos por su ID
	 * @param id_cliente identificador del cliente
	 * @return objeto Cliente si existe y null si no existe
	 */
	public Clientes clienteID(int id_cliente) {
		Clientes cliente= null;
		String sql= "SELECT * FROM clientes WHERE id_cliente=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setInt(1, id_cliente);
			ResultSet rs= ps.executeQuery();
			if(rs.next()) {
				cliente= new Clientes(rs.getInt("id_cliente"), rs.getString("nombre"), rs.getString("dni"), rs.getString("email"));
				
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return cliente;
	}
	/**
	 * Actualiza los datos de un cliente por su id
	 * @param Objeto Cliente con los nuevos datos
	 */
	public void actualizarCliente(Clientes cliente) {
		String sql= "UPDATE clientes SET nombre=?, dni=?, email=? WHERE id_cliente=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setString(1, cliente.getNombre());
			ps.setString(2, cliente.getDni());
			ps.setString(3, cliente.getEmail());
			ps.setInt(4, cliente.getId_cliente());
			int filas= ps.executeUpdate();
			if(filas>0) {
				System.out.println("Cliente actualizado correctamente");
			}else {
				System.out.println("El cliente no ha sido actualizado");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
