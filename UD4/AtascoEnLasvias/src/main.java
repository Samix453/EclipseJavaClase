import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		// declarar constantes

		// declarar variables
		int numeroTrenes;

		// preguntar al usuario cuantos trenes va a haber
		System.out.print("Cuántos trenes hay: ");
		numeroTrenes = teclado.nextInt();
		int[] velocidadTren = new int[numeroTrenes];
		for (int i = 0; i < numeroTrenes; i++) {
			System.out.print("Velocidad del tren " + (i + 1) + ": ");
			velocidadTren[i] = teclado.nextInt();
		}

		for (int j = 0; j < velocidadTren.length; j++) {
			System.out.println("velocidad del tren " + (j + 1) + ": " + velocidadTren[j]);
		}

	}

}
