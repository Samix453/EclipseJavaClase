
public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int resultadoDado;
		int sumaTotal = 0;
		
		for (int i = 0; i < 10; i++) {
			do {
				resultadoDado = (int) (Math.random() * 7);
			} while (resultadoDado <= 0);
			System.out.println(resultadoDado);
			sumaTotal = sumaTotal + resultadoDado;
		}
		System.out.print("el resultado total es: " + sumaTotal);
	}

}
