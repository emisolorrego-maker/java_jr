package evaluacion2;

public class Ejercicio5 {

    public static void main(String[] args) {

        Persona p = new Persona("Laura", 28);

        System.out.println("Nombre: " + p.nombre);
        System.out.println("Edad: " + p.edad);

    }
}

class Persona {

    String nombre;
    int edad;

    public Persona(String nombre, int edad) {

        this.nombre = nombre;
        this.edad = edad;

    }
}