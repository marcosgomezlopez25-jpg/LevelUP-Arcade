package model;

public class Clientes {
	
	private int id_cliente;
	private String nombre;
	private String dni;
	private String email;
	public Clientes(int id_cliente, String nombre, String dni, String email) {
		super();
		this.id_cliente = id_cliente;
		this.nombre = nombre;
		this.dni = dni;
		this.email = email;
	}
	public int getId_cliente() {
		return id_cliente;
	}
	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}
