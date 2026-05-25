package model;

public class Proveedores {
	private int id_proveedor;
	private String nombre_empresa;
	private String email;
	public Proveedores(int id_proveedor, String nombre_empresa, String email) {
		super();
		this.id_proveedor = id_proveedor;
		this.nombre_empresa = nombre_empresa;
		this.email = email;
	}
	public int getId_proveedor() {
		return id_proveedor;
	}
	public void setId_proveedor(int id_proveedor) {
		this.id_proveedor = id_proveedor;
	}
	public String getNombre_empresa() {
		return nombre_empresa;
	}
	public void setNombre_empresa(String nombre_empresa) {
		this.nombre_empresa = nombre_empresa;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
