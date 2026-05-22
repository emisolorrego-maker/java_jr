package dia6_Uenobus;

public class Transaccion {
	//
	String tipo;// viaje o recarga
	long monto;
	String fecha;
	Tarjeta tarjeta;
	
	// contructor
	public Transaccion(String t, long m, String f, Tarjeta tj) {
		tipo = t;
		monto = m;
		fecha = f;
		tarjeta = tj;
	}
	public boolean procesar() {
		// hay que restar, recargar: hay que suemar
		if(tipo.equals("recarga")) {
			tarjeta.cargarSaldo(monto);
			
		}else if(tipo.equals("viaje")) {
			if(tarjeta.getSaldo() >= monto) {
				tarjeta.descontarSaldo(monto);
				
			}else {
				return false;
			}
			
		}
		return true;//si se puedo cobrfer es true sino es false
	}
	

}
