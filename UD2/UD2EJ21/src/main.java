import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//variables
		int num1;
		int num2;
		int diferencia;
		
		System.out.print("inserta dos numeros: ");
		num1 = teclado.nextInt();
		System.out.print("Inserte otro numero: ");
		num2 = teclado.nextInt();
		
		if (num1 > num2) {
			diferencia = num1 / num2;
		} else {
			diferencia = num2 / num1;
		}
		
		
		
		
		
	}
}
