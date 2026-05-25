package dao;

import java.util.List;

import model.Proveedores;

public interface ProveedoresDAO {
	List<Proveedores> getProveedores();
	void addProveedores(Proveedores proveedor);
	void eliminarProveedor(int id_proveedor);
	void actualizarProveedor(Proveedores proveedor);
	Proveedores proveedorID(int id_proveedor);
}
