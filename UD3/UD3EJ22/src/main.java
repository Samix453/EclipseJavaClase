import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String palabra;
		int longitud;
		String upper;

		Scanner teclado = new Scanner(System.in);
		System.out.print("inserta una palabra: ");
		palabra = teclado.next();
		longitud = palabra.length();
		upper = palabra.toUpperCase();

		System.out.println("La palabra tiene " + longitud + " letras y en mayúsculas: " + upper);

	}

}
