import java.util.Scanner;

class PaqueteDemasiadoGrandeException extends RuntimeException { // PARA EL NUMERO DEMASIADO GRANDE
    public PaqueteDemasiadoGrandeException(String mensaje) {
        super(mensaje);
    }
}

public class MAIN {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner teclado = new Scanner(System.in);
        // constantes
        final int[] CAPACIDADES = { 40, 40, 70, 70, 100 };

        // variables
        boolean[] ocupadas = new boolean[CAPACIDADES.length];
        int tamano;
        int posicion;
        int rechazados = 0;
        int almacenados = 0;
        int libres;

        while (true) {
            // Pedir el tamaño lo primero
            System.out.print("Tamaño del paquete: ");
            tamano = teclado.nextInt();
            // si es 0: termina==========================
            if (tamano == 0) {
                System.out.println("FIN_RECEPCION");
                break;
            }

            try {
                posicion = buscarTaquilla(CAPACIDADES, ocupadas, tamano);
                if (posicion == -1) {
                    System.out.println("RECHAZADO=SIN_TAQUILLA");
                    rechazados++;
                } else {
                    System.out.println("ALMACENADO_EN=" + (posicion + 1)); // DONDE LO ALMACENA?
                    ocupadas[posicion] = true;
                    almacenados++;

                }
            } catch (IllegalArgumentException e) {
                System.out.println("RECHAZADO=" + e.getMessage()); // SI INSERTAMOS UN NUMERO NEGATIVO TXT
                rechazados++;
            } catch (PaqueteDemasiadoGrandeException e) {
                System.out.println("RECHAZADO=" + e.getMessage()); // DEMASIADO GRANDE TXT
                rechazados++;
            }

            if (contarOcupadas(ocupadas) == ocupadas.length) { // SI SE LLENA: TERMINAR
                System.out.println("CONSIGNA_LLENA");
                break;
            }
        }

        libres = ocupadas.length - almacenados;// calculo de cuántas hay restantes libres
        // =======resumen======
        System.out.println("--- RESUMEN ---");
        System.out.println("ALMACENADOS=" + almacenados);
        System.out.println("RECHAZADOS=" + rechazados);
        System.out.println("OCUPADAS=" + contarOcupadas(ocupadas));
        System.out.println("LIBRES=" + libres);
        
    }

    public static int buscarTaquilla(int[] capacidades, boolean[] ocupadas, int tamano) {
        int posicion = -1;
        if (tamano < 0) {
            throw new IllegalArgumentException("TAMANO_NEGATIVO"); // COMPROBAR SI ES NEGATIVO
        } else if (tamano > 100) {
            throw new PaqueteDemasiadoGrandeException("DEMASIADO_GRANDE"); // COMPROBAR SI ES DEMASIADO GRANDE
        }
        for (int i = 0; i < capacidades.length; i++) {
            if (!ocupadas[i] && capacidades[i] >= tamano) {
                posicion = i;
                break;
            }
        }
        return posicion;
    }
/**
 * 
 * @param ocupadas 
 * 
 * 
 * 
 * 
 * nigegrbbnfeife
 * fewf
 * ewf
 * f
 * 45y65ytry
 * y54y54
 * @return
 */
    public static int contarOcupadas(boolean[] ocupadas) {
        int cantidad = 0;
        for (int i = 0; i < ocupadas.length; i++) {
            if (ocupadas[i]) {
                cantidad++;
            }
        }

        return cantidad;
    }

}









