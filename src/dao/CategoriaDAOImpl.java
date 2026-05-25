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
 * El DAO de categoria se encarga de gestionar todas las opereaciones CRUD de la tabla categoria
 * Incluye las operaciones:
 * Listar categoria
 * Agregar categoria
 * Eliminar categoria
 * Actualizar categoria
 */
public class CategoriaDAOImpl implements CategoriaDAO{
	/**
	 * @return lista de las categorias almacenadas en la base de datos
	 */
	@Override 
	public List<Categoria> getCategoria(){
		List<Categoria> lista= new ArrayList<>();
		String sql= "SELECT * FROM categoria";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			Statement stmt= conexion.createStatement();
			ResultSet rs= stmt.executeQuery(sql);
			while(rs.next()){
				Categoria c= new Categoria(rs.getInt(1), rs.getString("nombre"));
				lista.add(c);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		return lista;
	}
	/**
	 * Inserta una nueva categoria
	 * @param  Objeto Categoria con los datos del INSERT
	 */
	public void addCategoria(Categoria categoria) {
		String sql= "INSERT INTO categoria(nombre) VALUES(?)";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setString(1, categoria.getNombre());
			ps.executeUpdate();
			System.out.println("Categoria añadida correctamente");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * Elimina una categoria de la base de datos por su ID
	 * @param id_categoria Identificador de la categoria que se va a eliminar
	 */
	public void eliminarCategoria(int id_categoria) {
		String sql= "DELETE FROM categoria WHERE id_categoria=?";
		try {
			Connection conexion=DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setInt(1, id_categoria);
			int filas=ps.executeUpdate();
			if(filas>0) {
				System.out.println("Categoria eliminada correctamente");
			}else {
				System.out.println("La categoria no se ha podido eliminar");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * Busca una categoria en la base de datos por su ID
	 * @param id_categoria identificador de la categoria
	 * @return objeto Categoria si existe y null si no existe
	 */
	public Categoria categoriaID(int id_categoria) {
		Categoria categoria= null;
		String sql= "SELECT * FROM categoria WHERE id_categoria=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setInt(1, id_categoria);
			ResultSet rs= ps.executeQuery();
			if(rs.next()) {
				categoria= new Categoria(rs.getInt("id_categoria"), rs.getString("nombre"));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return categoria;
	}
	/**
	 * Actualiza los datos de una categoria por su id
	 * @param Objeto Categoria con los nuevos datos
	 */
	public void actualizarCategoria(Categoria categoria) {
		String sql= "UPDATE categoria SET nombre=? WHERE id_categoria=?";
		try {
			Connection conexion= DatabaseConnection.getConnection();
			PreparedStatement ps= conexion.prepareStatement(sql);
			ps.setString(1, categoria.getNombre());
			ps.setInt(2, categoria.getId_categoria());
			int filas= ps.executeUpdate();
			if(filas>0) {
				System.out.println("Categoria actualizada correctamente");
			}else {
				System.out.println("La categoria no ha sido actualizada");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}
