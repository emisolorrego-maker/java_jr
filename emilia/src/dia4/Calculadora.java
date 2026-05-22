package dia4;

public class Calculadora {
	public static double sumar (float a, float b) {
		return a + b;
	}
		public static double restar (float a, float b) {
			return a - b;
		}
		public static double multiplicar (float a, float b) {
				return a * b;
			}
		public static double div (float a, float b) {
				return a / b;
			}
	public static void main(String[] args) {
		//sumar, restar, multiplicar.
		System.out.println("Suma: " + sumar(33,67));
		System.out.println("Resta: " + restar(20,10));
		System.out.println("Multiplicación: " + multiplicar(5,5));
		System.out.println("División: " + div(6,2));
	}
}
