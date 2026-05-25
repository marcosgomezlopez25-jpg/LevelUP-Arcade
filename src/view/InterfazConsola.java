/**
 * @author Marcos Gómez López
 * @version 1.1
 * @since 25/05/2026
 */
package view;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;
import java.util.Scanner;

import dao.CategoriaDAOImpl;
import dao.ClientesDAOImpl;
import dao.DatabaseConnection;
import dao.ProductoDAOImpl;
import dao.ProveedoresDAOImpl;
import model.Categoria;
import model.Clientes;
import model.Productos;
import model.Proveedores;
/**
 * Esta clase se encarga de:
 * Mostrar informacion por consola
 * Llamar a los metodos DAO
 * 
 * Permite gestion de productos, categorias, proveedores y clientes
 */
public class InterfazConsola {
	CategoriaDAOImpl categoriaDAO= new CategoriaDAOImpl();
	/**
	 * Muestra todas las categorias guardadas en la base de datos
	 */
	public void mostrarCategorias() {
		List<Categoria> lista= categoriaDAO.getCategoria();
		for(Categoria c: lista) {
			System.out.println(c.getId_categoria()+"--"+c.getNombre());
		}
	}
	/**
	 * Muestra todos los productos guardadas en la base de datos. Incluye la informacion del proveedor y de la categoria
	 */
	ProductoDAOImpl productosDAO= new ProductoDAOImpl();
	public void mostrarProductos() {
		List<Productos> lista= productosDAO.getProductos();
		for(Productos p: lista) {
			System.out.println(p.getId_producto()+"--"+p.getNombre()+"--"+p.getDescripcion()+"--"+p.getPrecio()+"--"+p.getStock()+"--"+p.getCategoria()+"--"+p.getProveedor());
		}
	}
	/**
	 * Muestra todos los proveedores guardadas en la base de datos
	 */
	ProveedoresDAOImpl proveedoresDAO= new ProveedoresDAOImpl();
	public void mostrarProveedores() {
		List<Proveedores> lista= proveedoresDAO.getProveedores();
		for(Proveedores p: lista) {
			System.out.println(p.getId_proveedor()+"--"+p.getNombre_empresa()+"--"+p.getEmail());
		}
	}
	/**
	 * Muestra todos los clientes guardadas en la base de datos
	 */
	ClientesDAOImpl clientesDAO= new ClientesDAOImpl();
	public void mostrarClientes() {
		List<Clientes> lista= clientesDAO.getClientes();
		for(Clientes c: lista) {
			System.out.println(c.getId_cliente()+"--"+c.getNombre()+"--"+c.getDni()+"--"+c.getEmail());
		}
	}
	/**
	 * Permite añadir un nuevo producto a la base de datos
	 */
	public void agregarProducto() {
		Scanner scan= new Scanner(System.in);
		System.out.print("Nombre: ");
		String nombre= scan.nextLine();
		System.out.print("Descripcion: ");
		String descripcion= scan.nextLine();
		System.out.print("Precio: ");
		Double precio= scan.nextDouble();
		System.out.print("Stock: ");
		int stock= scan.nextInt();
		System.out.print("ID Categoria: ");
		int categoria_id_categoria= scan.nextInt();
		System.out.print("ID Proveedor: ");
		int proveedores_id_proveedor= scan.nextInt();
		if(precio<=0) {
			System.out.println("El precio no puede ser negativo");
			return;
		}
		if(stock<0) {
			System.out.println("El stock no puede ser negativo");
			return;
		}
		if(nombre==null) {
			System.out.println("El nombre no es valido");
			return;
		}
		Productos p= new Productos(0, nombre, descripcion, precio, stock, categoria_id_categoria, proveedores_id_proveedor);
		productosDAO.addProducto(p);
	}
	/**
	 * Permite añadir una nueva categoria a la base de datos
	 */
	public void agregarCategoria() {
		Scanner scan = new Scanner(System.in);
		System.out.print("Nombre: ");
		String nombre= scan.nextLine();
		Categoria c= new Categoria(0, nombre);
		categoriaDAO.addCategoria(c);
	}
	/**
	 * Permite añadir un nuevo proveedor a la base de datos
	 */
	public void agregarProveedor() {
		Scanner scan= new Scanner(System.in);
		System.out.print("Nombre de la empresa: ");
		String nombre_empresa= scan.nextLine();
		System.out.print("Email de la empresa: ");
		String email=scan.nextLine();
		Proveedores p= new Proveedores(0, nombre_empresa, email);
		proveedoresDAO.addProveedores(p);
	}
	/**
	 * Permite añadir un nuevo cliente a la base de datos
	 */
	public void agregarCliente() {
		Scanner scan= new Scanner(System.in);
		System.out.print("Nombre del cliente: ");
		String nombre= scan.nextLine();
		System.out.print("Dni del cliente: ");
		String dni= scan.nextLine();
		System.out.print("Email del cliente: ");
		String email= scan.nextLine();
		Clientes c= new Clientes(0, nombre, dni, email);
		clientesDAO.addClientes(c);
	}
	/**
	 * Elimina un producto por su id
	 */
	public void deleteProducto() {
		Scanner scan= new Scanner(System.in);
		System.out.print("Introduce el ID del producto que quieres eliminar: ");
		int id_producto= scan.nextInt();
		productosDAO.eliminarProducto(id_producto);
	}
	/**
	 * Elimina una categoria por su id
	 */
	public void deleteCategoria() {
		Scanner scan= new Scanner(System.in);
		System.out.print("Introduce el ID de la categoria que quieres eliminar: ");
		int id_categoria= scan.nextInt();
		categoriaDAO.eliminarCategoria(id_categoria);;
	}
	/**
	 * Elimina un proveedor por su id
	 */
	public void deleteProveedor() {
		Scanner scan= new Scanner(System.in);
		System.out.print("Introduce el ID del proveedor que quieres eliminar: ");
		int id_proveedor= scan.nextInt();
		proveedoresDAO.eliminarProveedor(id_proveedor);
	}
	/**
	 * Elimina un cliente por su id
	 */
	public void deleteCliente() {
		Scanner scan= new Scanner(System.in);
		System.out.print("Introduce el ID del cliente que quieres eliminar: ");
		int id_cliente= scan.nextInt();
		clientesDAO.eliminarClientes(id_cliente);;
	}
	/**
	 * Actualiza los datos de un producto que ya existe
	 */
	public void updateProducto() {
		Scanner scan= new Scanner(System.in);
		mostrarProductos();
		System.out.print("Producto a actualizar por ID: ");
		int id= scan.nextInt();
		Productos producto= productosDAO.productoID(id);
		if(producto==null) {
			System.out.println("Producto no encontrado");
			return;
		}
		scan.nextLine();
		System.out.print("Nombre: ");
		String nombre= scan.nextLine();
		System.out.print("Descripcion: ");
		String descripcion= scan.nextLine();
		System.out.print("Precio: ");
		Double precio= scan.nextDouble();
		System.out.print("Stock: ");
		int stock= scan.nextInt();
		System.out.print("ID Categoria: ");
		int categoria_id_categoria= scan.nextInt();
		System.out.print("ID Proveedor: ");
		int proveedores_id_proveedor= scan.nextInt();
		if(precio<=0) {
			System.out.println("El precio no puede ser negativo");
			return;
		}
		if(stock<0) {
			System.out.println("El stock no puede ser negativo");
			return;
		}
		if(nombre==null) {
			System.out.println("El nombre no es valido");
			return;
		}
		Productos p= new Productos(id, nombre, descripcion, precio, stock, categoria_id_categoria, proveedores_id_proveedor);
		productosDAO.actualizarProducto(p);
	}
	/**
	 * Actualiza los datos de una categoria que ya existe
	 */
	public void UpdateCategoria() {
		Scanner scan= new Scanner(System.in);
		mostrarCategorias();
		System.out.print("Categoria a actualizar por ID: ");
		int id= scan.nextInt();
		Categoria categoria= categoriaDAO.categoriaID(id);
		if(categoria==null) {
			System.out.println("Categoria no encontrada");
			return;
		}
		scan.nextLine();
		System.out.print("Nombre: ");
		String nombre= scan.nextLine();
		Categoria c= new Categoria(id, nombre);
		categoriaDAO.actualizarCategoria(c);
	}
	/**
	 * Actualiza los datos de un proveedor que ya existe
	 */
	public void UpdateProveedor() {
		Scanner scan= new Scanner(System.in);
		mostrarProveedores();
		System.out.print("Proveedor a actualizar por ID: ");
		int id= scan.nextInt();
		Proveedores proveedor = proveedoresDAO.proveedorID(id);
		if(proveedor==null) {
			System.out.println("Proveedor no encontrado");
			return;
		}
		scan.nextLine();
		System.out.print("Nombre de la empresa: ");
		String nombre_empresa= scan.nextLine();
		System.out.print("Email de la empresa: ");
		String email= scan.nextLine();
		Proveedores p= new Proveedores(id, nombre_empresa, email);
		proveedoresDAO.actualizarProveedor(p);;
	}
	
	/**
	 * Actualiza los datos de un cliente que ya existe
	 */
	public void UpdateCliente() {
		Scanner scan= new Scanner(System.in);
		mostrarClientes();
		System.out.print("Cliente a actualizar por ID: ");
		int id= scan.nextInt();
		Clientes cliente = clientesDAO.clienteID(id);
		if(cliente==null) {
			System.out.println("Cliente no encontrado");
			return;
		}
		scan.nextLine();
		System.out.print("Nombre del cliente: ");
		String nombre= scan.nextLine();
		System.out.print("Dni del cliente: ");
		String dni= scan.nextLine();
		System.out.print("Email del cliente: ");
		String email= scan.nextLine();
		Clientes c= new Clientes(id, nombre, dni, email);
		clientesDAO.actualizarCliente(c);;
	}
	
	
}
