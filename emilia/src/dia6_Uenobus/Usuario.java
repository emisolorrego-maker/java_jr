package dia6_Uenobus;

public class Usuario {
	//Atributos
	private String nombre, telefono;
	private int cedula;
	public Usuario() {}
	//cargar = set, mostrat= get
	public void setNombre(String n) {
		nombre = n;
	}
	public void setCedula(int c) {
		cedula = c;
	}
	public void setTelefono(String t) {
		telefono = t;
	}
	public String getNombre() {
		return nombre;
	}
	public int getCedula() {
		return cedula;
	}
	public String getTelefono() {
		return telefono;
	}
	}

