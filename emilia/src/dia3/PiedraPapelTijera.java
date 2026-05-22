package dia3;
import  java.util.Random;
import java.util.Scanner;

public class PiedraPapelTijera {
	public static void main(String[] args) {
	    int aleatorio, opcion;
	    Scanner sc = new Scanner(System.in);
	    Random rand = new Random();

	    do {
	        //piedra 1, papel 2, tijera 3
	        System.out.println("Elige: ");
	        System.out.println("1. Piedra\n2.Papel\n3.Tijera\n0. Salir\nOpcion: ");
	        opcion = sc.nextInt();
	        if (opcion != 0) {
	        aleatorio = rand.nextInt(1,4);
	        switch(opcion) {
	        case 1:
	            System.out.println("Elegiste PIEDRA");
	            break;
	        case 2:
	            System.out.println("Elegiste PAPEL");
	            break;

	        case 3:
	            System.out.println("Elegiste TIJERA");
	            break;
	        default:
	            System.out.println("Gracias por jugar :)");
	        }
	        

	        switch(aleatorio) {
	        case 1:
	            System.out.println("Yo elegí PIEDRA");
	            break;
	        case 2:
	            System.out.println("Yo elegí PAPEL");
	            break;
	        case 3:
	            System.out.println("Yo elegí TIJERA");
	            break;
	        default:
	            System.out.println("Nose que me pasa :(");
	        }

	        if(opcion == 2 && aleatorio == 1) {
	            System.out.println("Haz ganado (* ￣︿￣)");
	        }else if(opcion == 3 && aleatorio == 2) {
	            System.out.println("Haz ganado (* ￣︿￣)");
	        }else if(opcion == 1 && aleatorio == 3) {
	            System.out.println("Haz ganado (* ￣︿￣)");
	        }else if(opcion == 1 && aleatorio == 2) {
	            System.out.println("Perdiste ヽ(≧□≦)ノ");
	        }else if(opcion == 3 && aleatorio == 1) {
	            System.out.println("Perdiste (✿◡_◡)");
	        }else if(opcion == 2 && aleatorio == 3) {
	            System.out.println("Perdiste ヽ(≧□≦)ノ");
	        }else if(opcion == aleatorio) {
	            System.out.println("Empate ʘ__ʘ");
	        }
	        } else {
                  
                System.out.println("Gracias por jugar :)");
            }

	    }while(opcion != 0);

	}

}
