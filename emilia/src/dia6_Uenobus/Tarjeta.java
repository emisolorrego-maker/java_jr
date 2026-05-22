package dia6_Uenobus;

public class Tarjeta {
	//atributos
	String idTarjeta;
	Usuario usuario;
	long saldo;
	//contructor
	public Tarjeta(String id, Usuario u) {
		idTarjeta = id;
		usuario = u;
		saldo = 0;
	}
//metodos
	public void cargarSaldo(long monto) {
		saldo= saldo + monto;
	}
	public void descontarSaldo(long monto) {
		saldo = saldo - monto;
	}
	public long getSaldo() {
		return saldo;
	}
}
