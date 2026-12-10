import java.util.Random;
import java.util.Scanner;

public class PokemonArena {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		Random aleatorio = new Random();

		// crear pokemons
		pokemon Pikachu = new pokemon("Pikachu", 35, 13, 3);
		pokemon Squirtle = new pokemon("Squirtle", 45, 10, 6);
		pokemon Charizard = new pokemon("Charizard", 50, 11, 5);

		pokemon activo = Pikachu;
		pokemon reserva = Squirtle;

		// constantes
		final int cura = 15;

		// variables y cosas de mas sigmas
		int vidaPikachu;
		int vidaSquirtle;
		int vidaCharizard;
		int accion;
		int ataque;
		int modif;
		int ataqueTotal;

		while (true) {

			// primer paso =======================
			// comprobar vida
			vidaPikachu = Pikachu.getPs();
			vidaSquirtle = Squirtle.getPs();
			vidaCharizard = Charizard.getPs();

			if (Pikachu.estaDebilitado() == true && activo == Pikachu && Squirtle.estaDebilitado() == false) { // pikachu
																												// muerto
																												// pero
																												// squirtle
																												// vivo
				activo = Squirtle;
				reserva = Pikachu;
				System.out.println("Pikachu debilitado, Squirtle SAL!");
			} else if (Squirtle.estaDebilitado() == true && activo == Squirtle && Pikachu.estaDebilitado() == false) { // Squirtle
																														// vivo
																														// pero
																														// Pikachu
																														// vivo
				activo = Pikachu;
				reserva = Squirtle;
			} else if (Pikachu.estaDebilitado() == true && activo == Pikachu && Squirtle.estaDebilitado() == true) { // pikachu
																														// muerto
																														// y
																														// el
																														// otro
				System.out.println("TE HAS QUEDADO SIN POKEMONS");
				System.out.println("Te has desmayado...!");
				break;
			} else if (Squirtle.estaDebilitado() == true && activo == Squirtle && Pikachu.estaDebilitado() == true) { // Squirtle
																														// muerto
																														// y
																														// el
																														// otro
				System.out.println("TE HAS QUEDADO SIN POKEMONS");
				System.out.println("Te has desmayado...!");
				break;
			} else if (Charizard.estaDebilitado() == true) { // señor mierdarizard muerto
				System.out.println("Charizard debilitado!");
				System.out.println("Has ganado!");
				break;
			}

			// INICIO PELEA REAL!!!!!!!!!!!!!!!!
			// ============================================================
			// UI
			System.out.println("===========================");
			System.out.println("| 1. Atacar   2. Mochila  |");
			System.out.println("| 3. PKMN     4. Huir     |");
			System.out.println("===========================");
			accion = teclado.nextInt();

			switch (accion) {
			case 1:
				if (activo == Pikachu) {
					ataque = Pikachu.getAtaque();
					Charizard.recibirDanio(ataque);
					modif = aleatorio.nextInt(5);
					ataqueTotal = ataque + modif;
					System.out.println("Pikachu ha usado Impactrueno");
					System.out.println("Ha hecho " + ataqueTotal + "PS de daño");

				} else if (activo == Squirtle) {
					Squirtle.getAtaque();
					ataque = Squirtle.getAtaque();
					Charizard.recibirDanio(ataque);
					modif = aleatorio.nextInt(5);
					ataqueTotal = ataque + modif;
					System.out.println("Squirtle ha usado Hidropulso");
					System.out.println("Es supereficaz!!!");
					System.out.println("Ha hecho " + ataqueTotal + "PS de daño");
				}
				if (Charizard.estaDebilitado() == true) { // señor mierdarizard muerto
					System.out.println("Charizard debilitado!");
					System.out.println("Has ganado!");
					break;
				}
				break;
			case 2: // MOCHILAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA
				while (true) {
					System.out.println("==========MOCHILA==========");
					System.out.println("| 1. Poción               |");
					System.out.println("| 2. Pokeball             |");
					System.out.println("===========================");
					accion = teclado.nextInt();

					if (accion == 1 && activo == Pikachu) {
						Pikachu.curar(cura);
						System.out.println("Pikachu ha recuperado: " + cura + "PS");
						break;
					} else if (accion == 1 && activo == Squirtle) {
						Squirtle.curar(cura);
						System.out.println("Squirtle ha recuperado: " + cura + "PS");
						break;
					} else if (accion == 2) {
						System.out.println("Estás en un combate!");
						System.out.println("Cada cosa a su tiempo!");
					} else {
						System.out.println("Estás en un combate!");
						System.out.println("Cada cosa a su tiempo!");
					}
				}
				if (Charizard.estaDebilitado() == true) { // señor mierdarizard muerto
					System.out.println("Charizard debilitado!");
					System.out.println("Has ganado!");
					break;
				}
				break;
			case 3: // CAMBIO POKEEEMOOOOOONNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNN
				while (true) {
					System.out.println("==========POKEMON==========");
					System.out.println("| 1. Pikachu              |");
					System.out.println("| 2. Squirtle             |");
					System.out.println("===========================");
					accion = teclado.nextInt();

					if (accion == 1 && activo == Squirtle) {
						activo = Pikachu;
						System.out.println("Vuelve Squirtle, Sal Pikachu!");
						break;
					} else if (accion == 2 && activo == Pikachu) {
						activo = Squirtle;
						System.out.println("Vuelve Pikachu, Sal Squirtle!");
						break;
					} else if (accion == 1 && activo == Pikachu) {
						System.out.println("Pikachu ya esta en combate!");
					} else if (accion == 2 && activo == Squirtle) {
						System.out.println("Squirtle ya esta en combate!");
					} else {
						System.out.println("Accion no válida!");
					}
				}
				if (Charizard.estaDebilitado() == true) { // señor mierdarizard muerto
					System.out.println("Charizard debilitado!");
					System.out.println("Has ganado!");
					break;
				}
				break;
			case 4: // INECESARIPOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
				System.out.println("Estás en un combate!");
				System.out.println("Cada cosa a su tiempo!");
				break;
			}

			// ataque Charizard modo sigma

			// me acabo de dar cuenta que no hace falta que haga dos opciones si tengo lo de
			// activo
			// puedo poner activo(funcion) y depende de cual esté activo recibirá o hará la
			// accion el activo lol
			ataque = Charizard.getAtaque();
			activo.recibirDanio(ataque);
			modif = aleatorio.nextInt(5);
			ataqueTotal = ataque + modif;
			System.out.println("Charizard ha usado Anillo igneo");
			System.out.println("Ha hecho " + ataqueTotal + "PS de daño");
		} // while tru es parriba nigaaa ouu shi

	}

}
