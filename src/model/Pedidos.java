package model;

import java.sql.Date;

public class Pedidos {
	private int id_pedido;
	private int cantidad;
	private Date fecha_pedido;
	private int productos_id_producto;
	private int clientes_id_cliente;
	public Pedidos(int id_pedido, int cantidad, Date fecha_pedido, int productos_id_producto, int clientes_id_cliente) {
		super();
		this.id_pedido = id_pedido;
		this.cantidad = cantidad;
		this.fecha_pedido = fecha_pedido;
		this.productos_id_producto = productos_id_producto;
		this.clientes_id_cliente = clientes_id_cliente;
	}
	public int getId_pedido() {
		return id_pedido;
	}
	public void setId_pedido(int id_pedido) {
		this.id_pedido = id_pedido;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	public Date getFecha_pedido() {
		return fecha_pedido;
	}
	public void setFecha_pedido(Date fecha_pedido) {
		this.fecha_pedido = fecha_pedido;
	}
	public int getProductos_id_producto() {
		return productos_id_producto;
	}
	public void setProductos_id_producto(int productos_id_producto) {
		this.productos_id_producto = productos_id_producto;
	}
	public int getClientes_id_cliente() {
		return clientes_id_cliente;
	}
	public void setClientes_id_cliente(int clientes_id_cliente) {
		this.clientes_id_cliente = clientes_id_cliente;
	}
	
}
