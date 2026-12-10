import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		int contadorValores = 0;
		int valores;
		int maximoActual;
		int sumaValores = 0;
		int valorMaximo = 0;
		boolean valorNuevoMaximo;
		
		do {
			System.out.println("Introduzca seis valores enteros que no sean negativos");
			valores = teclado.nextInt();
			System.out.println(contadorValores);
			if (valores > 0) {
				sumaValores = sumaValores + valores;
				contadorValores++;
			if (valorNuevoMaximo = valores > valorMaximo) {
				valorMaximo = valores;
				System.out.println("El nuevo valor maximo es;" +valorMaximo);
			}
			}
		}while(contadorValores < 6);
		
		boolean maximoContador = contadorValores >= 6;
		if (maximoContador) {
			System.out.print("La suma total de los seis valores es " +sumaValores);
		}
	}

}
