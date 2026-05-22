package dia4;

public class Test {
	 public static void main(String[] args) {
		 CalculadoraSimple casio = new CalculadoraSimple();
			 casio.cargarNumeros(10,15);
			 double resultado=casio.sumar();
			 System.out.println("La respuesta es: " + resultado);
			 casio.cargarNumeros(10,5);
			 double resultado1=casio.restar();
			 System.out.println("La respuesta es: " + resultado1);
			 casio.cargarNumeros(10,5);
			 double resultado2=casio.multi();
			 System.out.println("La respuesta es: " + resultado2);
		 

		 
	 }
}
