import java.util.InputMismatchException;
import java.util.Scanner;

class MovimientoFueraTunelException extends RuntimeException {
	public MovimientoFueraTunelException(String mensaje) {
		super(mensaje);
	}
}

class EnergiaNoSuficienteException extends RuntimeException {
	public EnergiaNoSuficienteException(String mensaje) {
		super(mensaje);
	}
}

public class ControlRover {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		// constantes
		final int LIMITE_IZQUIERDA = 0;
		final int LIMITE_DERECHA = 20;
		final int VELOCIDAD = 3;
		final int CONSUMO_MOVIMIENTO = 2;
		final int CONSUMO_ESCAN = 1;
		// variables
		int energia = 10;
		int energiaGastada = 0;
		int posicion = 10;
		int comando;
		int rechazados = 0;
		boolean valido = false;
		String zona = null;

		while (true) { // ============================== while true
			System.out.println("===Control Rover==="); // MENU PRINCIPAL
			System.out.println("1. Movimiento Izquierda");
			System.out.println("2. Movimiento Derecha");
			System.out.println("3. Escanear");
			System.out.println("0. Salir");
			comando = teclado.nextInt();

			if (comando == 0) { // SALIR SI COMANDO EJECUTADO ES 0
				System.out.println("FIN_CONTROL");
				break;
			}

			try { // Empieza el codigo sujeto a errores

				if (comando == 1 && energia > 0) { // COMANDO IZQUIERDA
													// 1.------------------------------------------111111111
					ComprobarDentroFueraTunelIzquierda(posicion, LIMITE_IZQUIERDA, LIMITE_DERECHA, VELOCIDAD);
					ComprobarEnergiaSuficiente(energia, CONSUMO_MOVIMIENTO);
					posicion = posicion - VELOCIDAD;
					energia = energia - CONSUMO_MOVIMIENTO;
					energiaGastada = energiaGastada + CONSUMO_MOVIMIENTO;

				} else if (comando == 2 && energia > 0) { // COMANDO DERECHA
															// 2.-------------------------------------222222222
					ComprobarDentroFueraTunelDerecha(posicion, LIMITE_IZQUIERDA, LIMITE_DERECHA, VELOCIDAD);
					ComprobarEnergiaSuficiente(energia, CONSUMO_MOVIMIENTO);
					posicion = posicion + VELOCIDAD;
					energia = energia - CONSUMO_MOVIMIENTO;
					energiaGastada = energiaGastada + CONSUMO_MOVIMIENTO;
				} else if (comando == 3 && energia > 0) { // COMANDO ESCAN
															// 3.---------------------------------------33333333
					ComprobarEnergiaSuficiente(energia, CONSUMO_ESCAN);
					energia = energia - CONSUMO_ESCAN;
					if (posicion >= 0 && posicion <= 4) {
						zona = "ENTRADA";
					} else if (posicion >= 5 && posicion <= 15) {
						zona = "CENTRAL";
					} else if (posicion >= 16 && posicion <= 20) {
						zona = "FONDO";
					}
					System.out.println("ESCANEO=" + zona);
				} else if (comando < 0) { // COMANDO ERRONEO NEGATIVO
					System.out.println("RECHAZADO=COMANDO_INVALIDO");
				} else { // COMANDO ERRONEO
					System.out.println("RECHAZADO=");
				}

			} catch (MovimientoFueraTunelException e) {
				System.out.println("RECHAZADO=" + e.getMessage()); // ERROR MOVIMIENTO
				rechazados++;
			} catch (EnergiaNoSuficienteException e) {
				System.out.println("RECHAZADO=" + e.getMessage()); // ERROR ENERGIA
			} catch (InputMismatchException e) {
				System.out.println("RECHAZADO=" + e.getMessage()); // SI NO ES NUMERICO
				teclado.nextLine();
			}

			System.out.println("POSICION=" + posicion);
			System.out.println("ENERGIA_GASTADA=" + energiaGastada);
			System.out.println("ENERGIA_RESTANTE=" + energia);

		} // =========================================== fin while true

	}

	public static void ComprobarDentroFueraTunelIzquierda(int posicion, int limiteIzquierda, int limiteDerecha,
			int velocidad) {
		int resta = posicion - velocidad;

		if (resta < limiteIzquierda) { // COMPROBANDO SI SALE DEL TUNEL
			throw new MovimientoFueraTunelException("LIMITE_TUNEL"); // TEXTO DEL ERROR FUERA DEL LIMITE
		}
	}

	public static void ComprobarDentroFueraTunelDerecha(int posicion, int limiteIzquierda, int limiteDerecha,
			int velocidad) {
		int suma = posicion + velocidad;

		if (suma > limiteDerecha) { // COMPROBANDO SI SALE DEL TUNEL
			throw new MovimientoFueraTunelException("LIMITE_TUNEL"); // TEXTO DEL ERROR FUERA DEL LIMITE
		}
	}

	public static void ComprobarEnergiaSuficiente(int energia, int consumo) {
		int resta = energia - consumo;
		if (resta < 0) { // COMPROBANDO SI SALE DEL TUNEL
			throw new EnergiaNoSuficienteException("SIN_ENERGIA"); // TEXTO DEL ERROR FUERA DEL LIMITE
		}
	}

}
