package dia8_Coleccion;

import java.util.Random;
import java.util.Scanner;

public class Adivinanzas {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Random random = new Random();
		int numeroSecreto = random.nextInt(100) + 1;
		int intento;
		int intentoRealizados = 0;
		System.out.println("¡Bienvenido al juego de adivinanza!");
		System.out.println("Estoy pensando en un número entre 1 y 100.¿Puedes adivinar cúal es?");
		
		do {
			System.out.println("Introduce un  numero");
			intento = scanner.nextInt();
			intentoRealizados++;
			
			if(intento < numeroSecreto) {
				System.out.println("Demasiado bajo. Inténtalo de nuevo");
		
			}else if (intento > numeroSecreto) {
				System.out.println("Demasiado alto. Inténtalo de nuevo.");
				
			}else {
				System.out.println("¡Felicidades!Adivinaste el número en " + intentoRealizados + " intentos ");
				
			}
			
			
			
		
		}while (intento != numeroSecreto);
		
		
		scanner.close();

	}
	
}
