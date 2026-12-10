package ud2ej30;

import java.util.InputMismatchException;
import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner (System.in);
		//variables
		int edad;
		
		System.out.print("pon tu edad: ");
		edad = teclado.nextInt();
		try {
		
		if (edad<0) {
			System.out.println("edad no valida");
		} else if (edad <=25) {
			System.out.println("categoría A");
		} else if (edad<=50) {
			System.out.println("categoria B");
		} else {
			System.out.println("categoria C");
		}
		
		} catch(InputMismatchException e){
			System.out.println("entrada no valida");
		}
	}

}
