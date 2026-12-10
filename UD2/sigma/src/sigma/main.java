package sigma;

import java.util.Scanner;
import java.util.InputMismatchException;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		try {
			System.out.println("nigegrf rgebioe");
			int numero = teclado.nextInt();
			System.out.println("El valor del numero es: " + numero);
		} catch(InputMismatchException e){
			System.out.println("el valor es erroneo porq bal bla...");
		}finally {
			System.out.println("nigger");
		}
		
	}
}
