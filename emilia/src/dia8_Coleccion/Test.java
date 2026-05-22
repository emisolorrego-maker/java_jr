package dia8_Coleccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Test {
	public static void main(String[] args) {
		List<Productos> productos;
		productos = new ArrayList<>();
		Productos p1 = new  Productos(123, "Laptop", 1.200);
		productos.add(p1);
		productos.add(new Productos(2, "Mouse", 25.50));
		productos.add(new Productos(3,"Teclado", 45.0));
		//imprimir
		for(Productos p:productos) {
			System.out.println(p.toString());
			
			
		}
		System.out.println("ingrese el codigo a buscar");
		Scanner sc = new Scanner(System.in);
		int codigoBuscar = sc.nextInt();
		boolean existe = false;
		sc.close();
		
		for(Productos p:productos) {
			if(p.getCodigo() == codigoBuscar){
			System.out.println(p);
			existe = true;
			break;
		}
			
	}

	if(!existe) {
		System.out.println("Producto no existe");
	}
	
	//eliminar producto
	productos.removeIf(p -> p.getCodigo() == 1);
	
	//imprimir
	for(Productos p:productos) {
	System.out.println(p.toString());
	}   
	
	}
}
