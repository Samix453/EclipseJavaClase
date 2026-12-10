import java.util.Random;

public class main {

	public static void main(String[] args) {
		Random aleatorio = new Random();
		
		int numero1 = aleatorio.nextInt(175000);
		int numero2 = aleatorio.nextInt(175000);
		int tries=0;
		
		while (numero1 != numero2){
			
			numero2 = aleatorio.nextInt(175000);
			tries++;
			
		}		
		System.out.println(numero1);
		System.out.println(numero2);
		System.out.println(tries);
	}

}
