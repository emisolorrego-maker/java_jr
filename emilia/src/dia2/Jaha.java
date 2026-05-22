package dia2;

public class Jaha {
	   public static void main(String[] args) {
		   String tipoPasajero = "e"; // p..e
		int Saldo = 10000;
		if(tipoPasajero == "P") {
			if(Saldo >= 3600) {
				Saldo = Saldo - 3600;
				System.out.println("Pasaje pagado");
			}else {
				System.out.println("Saldo insuficiente");
			}
		}else if(tipoPasajero == "e") {
			if(Saldo >= 1300) {
				Saldo -= 1300;
			System.out.println("pasaje pagado");
			}else {
				System.out.println("Saldo insuficiente");
			}
		}
		   System.out.println("Saldo actual:" + Saldo);   
	   }

}
