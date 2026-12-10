import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] casos = {7, -3, 15, 0, 10};
		 
        for (int nota : casos) {
            try {
                validarNota(nota);
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
	    
	}
	public static void validarNota(int nota) {
        if (nota < 0 || nota > 10) {
            throw new IllegalArgumentException(
                "Nota inválida: " + nota + ". Debe estar entre 0 y 10.");
        }
        System.out.println("Nota válida: " + nota);
    }
}
