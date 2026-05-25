package controller;

import java.util.List;
import java.util.Scanner;

import dao.CategoriaDAOImpl;
import model.Categoria;
import view.InterfazConsola;

public class Main {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		InterfazConsola vista= new InterfazConsola();
		int opciones;
		do {
			System.out.println("OPCIONES");
			System.out.println("Pulsa 1 para mostrar las categorias");
			System.out.println("Pulsa 2 para mostrar los productos ");
			System.out.println("Pulsa 3 para mostrar los proveedores");
			System.out.println("Pulsa 4 para mostrar los clientes");
			System.out.println("Pulsa 5 para añadir un nuevo producto");
			System.out.println("Pulsa 6 para añadir una nueva categoria");
			System.out.println("Pulsa 7 para añadir un nuevo proveedor");
			System.out.println("Pulsa 8 para añadir un nuevo cliente");
			System.out.println("Pulsa 9 para elimiar un producto");
			System.out.println("Pulsa 10 para eliminar una categoria");
			System.out.println("Pulsa 11 para elimiar un proveedor");
			System.out.println("Pulsa 12 para elimiar un cliente");
			System.out.println("Pulsa 13 para actualizar producto");
			System.out.println("Pulsa 14 para actualizar categoria");
			System.out.println("Pulsa 15 para actualizar proveedor");
			System.out.println("Pulsa 16 para actualizar cliente");
			System.out.println("Pulsa 17  para salir");
			System.out.print("Selecciona una opcion: ");
			opciones= scan.nextInt();
			switch(opciones) {
			case 1:
				System.out.println("----Tipos de Categorias----");
				vista.mostrarCategorias();
				break;
			case 2:
				System.out.println("----Productos----");
				vista.mostrarProductos();
				break;
			case 3:
				System.out.println("----Proveedores----");
				vista.mostrarProveedores();
				break;
			case 4:
				System.out.println("----Clientes----");
				vista.mostrarClientes();
				break;
			case 5:
				vista.agregarProducto();
				break;
			case 6:
				vista.agregarCategoria();
				break;
			case 7:
				vista.agregarProveedor();
				break;
			case 8:
				vista.agregarCliente();
				break;
			case 9:
				vista.deleteProducto();
				break;
			case 10:
				vista.deleteCategoria();
				break;
			case 11:
				vista.deleteProveedor();
				break;
			case 12:
				vista.deleteCliente();				
				break;
			case 13: 
				vista.updateProducto();
				break;
			case 14:
				vista.UpdateCategoria();
				break;
			case 15:
				vista.UpdateProveedor();
				break;
			case 16:
				vista.UpdateCliente();
				break;
				
			case 17: 
				System.out.println("Hasta la proxima");
				break;
			default:
				System.out.println("Opcion no valida. Intentelo de nuevo");
				break;
			}
		}while(opciones!=17);
		
		
		
		
		
		
		
		
	}
}
