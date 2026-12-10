package niggerarrays;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//variables
		int nota1;
		int nota2;
		int nota3;
		
		System.out.print("Inserta las notas: ");
		nota1 = teclado.nextInt();
		System.out.print("inserta la segunda nota: ");
		nota2 = teclado.nextInt();
		System.out.print("inserta la tercera nota: ");
		nota3 = teclado.nextInt();
		
		int[] notas = {nota1, nota2, nota3};
		
		System.out.print(notas[1] + notas[2] + notas[3]);
		
	}
	public static double calculaMedia (double[] arrayNotas) {
		double suma = 0;
		double media;
		int cantidadNotasArray = arrayNotas.length;
		
		for(int i=0; i<arrayNotas.length;i++) {
			suma = suma + arrayNotas[i];
		}
		media=suma/cantidadNotasArray;
		
		return media;
	}
}
