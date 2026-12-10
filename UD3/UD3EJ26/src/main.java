import java.util.*;

public class main {

	public static void main(String[] args) {
		Random aleatorio = new Random();

		Marcador jugador1 = new Marcador(0);
		Marcador jugador2 = new Marcador(0);

		final int RONDAS = 5;

		for (int i = 0; i < RONDAS; i++) {
			int puntos1 = aleatorio.nextInt(6) + 1;
			jugador1.sumar(puntos1);

			int puntos2 = aleatorio.nextInt(6) + 1;
			jugador2.sumar(puntos2);
		}

		int total1 = jugador1.consultar();
		int total2 = jugador2.consultar();

		System.out.println(total1);
		System.out.println(total2);

		if (total1 > total2) {
			System.out.println("jugador 1 ha ganado");
		} else if (total2 > total1) {
			System.out.println("jugador 2 ha ganado");
		} else if (total1 == total2) {

			System.out.println("hay empate, vamos a por el desempate");

			while (total1 == total2) {
				int puntos1 = aleatorio.nextInt(6) + 1;
				jugador1.sumar(puntos1);
				total1 = jugador1.consultar();

				int puntos2 = aleatorio.nextInt(6) + 1;
				jugador2.sumar(puntos2);
				total2 = jugador2.consultar();
			}

			System.out.println(total1);
			System.out.println(total2);
			if (total1 > total2) {
				System.out.println("jugador 1 ha ganado");
			} else if (total2 > total1) {
				System.out.println("jugador 2 ha ganado");
			}
		}
	}
}
