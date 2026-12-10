import java.util.*;

public class main {

	public static void main(String[] args) {
		Random aleatorio = new Random();
		StringBuilder sb = new StringBuilder();
		
		String[] palabras = {"java", "objeto", "clase", "metodo", "estado"};

		
		
		for (int i = 0; i <= 8; i++) {
			
			int seleccion = aleatorio.nextInt(5);
			String palabra = (palabras[seleccion]);
			sb.append(palabra + ", ");
			sb.append(palabra.toUpperCase()+ ", ");
			sb.append(palabra.length() + ", ");
			
		}
		
		String resultado = sb.toString();
		System.out.println(resultado);
		
	}

}
