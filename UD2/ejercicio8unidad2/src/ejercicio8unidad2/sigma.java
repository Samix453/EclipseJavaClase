package ejercicio8unidad2;

import java.util.Scanner;

public class sigma {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//variables
		int n = 0;
		int numero;
		
		System.out.print("pon el numero: ");
		numero = teclado.nextInt();
		
		if (numero < 0) {
			while (numero <= 0) {
				System.out.print("pon el numero: ");
				numero = teclado.nextInt();
			}
		}
		
		while (numero >= 0) {
			numero = numero / 10;
			n ++;
		}
		System.out.println("tu numero tiene " + n + " cifras");
	}

}
