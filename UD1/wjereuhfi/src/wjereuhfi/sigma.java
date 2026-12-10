package wjereuhfi;

import java.util.Scanner;

public class sigma {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		//constantes
		final int MAYORIA_EDAD = 18;
		
		//variables
		int dorsal;
		String nombre;
		int edad;
		int mesesProgramando;
		int puntuacion;
		int autorizacion = 1;
		int sancion;
		
		//pedir info
		
		do {
			System.out.print("Inserte su dorsal: ");
			dorsal = teclado.nextInt();
			if (dorsal == 0){
				break;
			}
			System.out.print("Ponga su nombre: "); // ====== poner nombre
			nombre = teclado.next();
			
			do {
				System.out.print("Cuántos años tienes: "); //poner edad
				edad = teclado.nextInt();
				if (edad < MAYORIA_EDAD) {
					System.out.print("Tienes autorización de tus padres? 1 = si | 0 = no: ");
					autorizacion = teclado.nextInt();
					break;
				}
			} while (edad <= 0);
			
			
			
		} while (dorsal < 0); //while de estructura completa 1
		
		System.out.println("successfully break");
	}
}




