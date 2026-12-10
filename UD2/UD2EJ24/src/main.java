import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//variables
		int [] numerosIntroducidos = new int[10];
		
		for (int i = 0; i<numerosIntroducidos.length; i ++) {
			System.out.print("introduce el numero en la posicion " + i + ": ");
			numerosIntroducidos[i]=pedirNumero();
		}
		System.out.println("el array introducido noseque")

	public static void pedirNumero () {
		Scanner teclado = new Scanner(System.in);
		int numeroIntroducido;
		do {
		numeroIntroducido=teclado.nextInt();
		if(numeroIntroducido<0) {
			System.out.println("el numero debe ser positivo");
			}
		} while()
	}
}
