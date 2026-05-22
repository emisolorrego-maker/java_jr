package evaluacion2;

public class Ejercicio8 {

    public static void main(String[] args) {

        Calculadora calc = new Calculadora();

        System.out.println("Suma int: " +
                calc.sumar(3, 5));

        System.out.println("Suma double: " +
                calc.sumar(2.5, 3.2));

    }
}

class Calculadora {

    public int sumar(int a, int b) {

        return a + b;

    }

    public double sumar(double a, double b) {

        return a + b;

    }
}