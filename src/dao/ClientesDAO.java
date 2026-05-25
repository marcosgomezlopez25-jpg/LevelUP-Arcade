package dao;

import java.util.List;

import model.Clientes;

public interface ClientesDAO {
	List<Clientes> getClientes();
	void addClientes(Clientes cliente);
	void eliminarClientes(int cliente);
	void actualizarCliente(Clientes cliente);
	Clientes clienteID(int id_cliente);
}
