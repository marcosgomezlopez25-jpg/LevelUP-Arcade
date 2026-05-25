package model;

public class Productos {
	private int id_producto;
	private String nombre;
	private String descripcion;
	private double precio;
	private int stock;
	private int categoria_id_categoria;
	private int proveedores_id_proveedor;
	private String categoria;
	private String proveedor;
	public Productos(int id_producto, String nombre, String descripcion, double precio, int stock,
			String categoria, String proveedor) {
		super();
		this.id_producto = id_producto;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.stock = stock;
		this.categoria = categoria;
		this.proveedor = proveedor;
	}
	public int getId_producto() {
		return id_producto;
	}
	public void setId_producto(int id_producto) {
		this.id_producto = id_producto;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public String getProveedor() {
		return proveedor;
	}
	public void setProveedor(String proveedor) {
		this.proveedor = proveedor;
	}
	public int getCategoria_id_categoria() {
		return categoria_id_categoria;
	}
	public void setCategoria_id_categoria(int categoria_id_categoria) {
		this.categoria_id_categoria = categoria_id_categoria;
	}
	public int getProveedores_id_proveedor() {
		return proveedores_id_proveedor;
	}
	public void setProveedores_id_proveedor(int proveedores_id_proveedor) {
		this.proveedores_id_proveedor = proveedores_id_proveedor;
	}
	public Productos(int id_producto, String nombre, String descripcion, double precio, int stock,
			int categoria_id_categoria, int proveedores_id_proveedor) {
		super();
		this.id_producto = id_producto;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
		this.stock = stock;
		this.categoria_id_categoria = categoria_id_categoria;
		this.proveedores_id_proveedor = proveedores_id_proveedor;
	}
	
	
}
