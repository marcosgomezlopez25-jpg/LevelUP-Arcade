package dao;

import java.util.List;

import model.Productos;

public interface ProductoDAO {
	List<Productos> getProductos();
	void addProducto(Productos producto);
	void eliminarProducto(int id_producto);
	void actualizarProducto(Productos producto);
	Productos productoID(int id_producto);
}
