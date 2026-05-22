package dia5_Pokemon;

public class Test {
	public static void main(String[] args) throws InterruptedException {
		Tipo elect = new Tipo();
		elect.setTipo("ELECTRICO");
		
		Tipo fire = new Tipo();
		fire.setTipo("FUEGO");
		
		Pokemon pikachu = new Pokemon(elect, "Pikachu", 10, 20, 15, 4);
		Pokemon charmander = new Pokemon(fire, "Charmander", 8, 15, 12, 3);
		//combate esmeralda
		Combate esmeralda = new Combate (pikachu, charmander);
		
		esmeralda.iniciar();
	}
}


