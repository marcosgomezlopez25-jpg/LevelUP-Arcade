package dao;

import java.util.List;

import model.Categoria;

public interface CategoriaDAO {
	List<Categoria> getCategoria();
	void addCategoria(Categoria categoria);
	void eliminarCategoria(int id_categoria);
	void actualizarCategoria(Categoria categoria);
	Categoria categoriaID(int id_categoria);
}
