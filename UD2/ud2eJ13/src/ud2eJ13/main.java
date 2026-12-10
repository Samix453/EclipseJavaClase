package ud2eJ13;

import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
	
		int valorIntroducido = 0;
		int primerValor;
		int valorMayor = 0;
		boolean valorMayorNuevo;
		int valorMenor = 0;
		boolean valorMenorNuevo;
		int sumaValores = 0;
		int sumaPositivos = 0;
		int sumaNegativos = 0;
		double media;
		int contador = 0;
		System.out.println("Introduce un valor numerico, excepto el -1");
		primerValor = teclado.nextInt();
		if(primerValor == -1) {
			System.out.println("No hay datos para resumir");
			}
			else {	
		do {
			System.out.println("Introduce un valor numerico;");
			valorIntroducido = teclado.nextInt();
			sumaValores = sumaValores + valorIntroducido;
			contador++;
			if (valorMayorNuevo = valorIntroducido > valorMayor) {
				valorMayor = valorIntroducido;
				System.out.println("El nuevo valor maximo es;" +valorMayor);
				}
			if (valorMenorNuevo = valorIntroducido < valorMayor) {
				valorMenor = valorIntroducido;
				System.out.println("El nuevo valor menor es;" +valorMenor);
				}
			if(valorIntroducido > 0 ) {
				sumaPositivos += valorIntroducido;
			}
			if(valorIntroducido < 0 ) {
				sumaNegativos += valorIntroducido;
			}
			media = sumaValores / contador;
		}while (valorIntroducido != 1);
		System.out.println("Suma total: " +sumaValores);
		System.out.println("Suma total de positivos: " +sumaPositivos);
		System.out.println("Suma total de negativos: " +sumaNegativos);
		System.out.println("Media: " + media);
		System.out.println("Valor mayor: " +valorMayor);
		System.out.println("Valor menor: " +valorMenor);
		
			}
	}

}
