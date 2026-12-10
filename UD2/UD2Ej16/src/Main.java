import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//variables
		int num;
		int cont;
		
		System.out.println("inserta un numero entero primico: ");
		num = teclado.nextInt();
		
		
		
	}
	
	public static int calculoDivisores(int numero) {
		int contador = 0;
		for (int i = 1; i<= numero; i++) {
			if (numero % i == 0) {
				contador++;
			}
		}
		return contador;
	}
	
	public static boolean esPrimo (int numero) {
		return calculoDivisores (numero) == 2 ;
	}
	
}
