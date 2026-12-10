package ocurrencia;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//variables
		int count = 0;
		double n;
		double suma = 0;
		double resultado;
		
		System.out.print("introduce las notas: ");
		n = teclado.nextInt();
		while (n > 0) {
			if (n > 0) {
				count = count + 1;
				suma = suma + n;
				System.out.print("Introduce la siguiente: ");
				n = teclado.nextInt();
			}
		}
		resultado = suma / count;
		System.out.println("la media es: " + resultado);
	}
}
