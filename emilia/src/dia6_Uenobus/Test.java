package dia6_Uenobus;

public class Test {
	public static void main(String [] args) {
		//tipo nombre = new constructor;
		Usuario pasajero = new Usuario();
		pasajero.setNombre("emilia");
		pasajero.setCedula(6657142);
		pasajero.setTelefono("0983868355");
		System.out.println("pasajero :" + pasajero.getNombre());
		//crear tarjeta
		Tarjeta tarjeta001 = new Tarjeta("001", pasajero);
		//cargar saldo
		Transaccion t1 = new Transaccion("recarga", 50000, "26/03/2025", tarjeta001);
		
		if(t1.procesar()) {
			System.out.println("Transaccion aceptada");
			
			
		}else {
			System.out.println("ERROR. No se pudo procesar");
			
		}
		System.out.println("Tu saldo actual es:" + tarjeta001.getSaldo());
		System.out.println("---------------------------------------");
		//segunda transaccion
		Transaccion t2 = new Transaccion("viaje",6000, "26/03/2025", tarjeta001);
		
		if(t2.procesar()) {
			System.out.println("Transaccion aceptada");
			
		}else {
			System.out.println("Error. no se pudo procesar.");
			
		}
			
		System.out.println("Tu saldo actual es:" + tarjeta001.getSaldo());
		
	}

}
