package dia5_Pokemon;
import java.util.Random;

public class Combate {
    Pokemon p1, p2;

    public Combate (Pokemon a, Pokemon b) {
        this.p1 = a;
        this.p2 = b;
    }

    public void iniciar() throws InterruptedException {
        Random r = new Random();
        int turno = r.nextInt(1, 3); 

        // bucle mientras no sea menor a 0
        while(p1.nivelVida > 0 && p2.nivelVida > 0) {
            System.out.println("\n" + p1.nombre + ": " + p1.nivelVida + " HP");
            System.out.println(p2.nombre + ": " + p2.nivelVida + " HP");
            if(turno == 1) {
                System.out.println("Ataca " + p1.nombre);
                if(p2.esquivar()) {
                    System.out.println(p2.nombre + " evadió el ataque");
                } else {
                    p2.nivelVida -= p1.atacar();
                    System.out.println(p2.nombre + " recibió el ataque");
                }
                turno = 2; 
            } else {
                System.out.println("Ataca " + p2.nombre);
                if(p1.esquivar()) {
                    System.out.println(p1.nombre + " evadió el ataque");
                } else {
                    p1.nivelVida -= p2.atacar();
                    System.out.println(p1.nombre + " recibió el ataque");
                }
                turno = 1;
            }
            Thread.sleep(2500);
        }
        //sale del bucle, anunciamos al ganador real
        System.out.println("\n--- EL COMBATE HA TERMINADO ---");
        if (p1.nivelVida > 0) {
            System.out.println("¡" + p1.nombre + " ha GANADO la pelea!");
        } else if (p2.nivelVida > 0) {
            System.out.println("¡" + p2.nombre + " ha GANADO la pelea!");
        } else {
            System.out.println("Ambos Pokémon han caído. ¡Es un empate!");
        }
    }
}
