import java.util.Scanner;

public class chapaiker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		int numeroInt;
		
		System.out.print("introduce un numero: ");
		numeroInt = teclado.nextInt();
		
		for (int n = 1; n <= numeroInt; n++) {
			for (int j = 1; j <= n; j++) {
				System.out.print(j);
			}
			System.out.println();
		}
	}

}

