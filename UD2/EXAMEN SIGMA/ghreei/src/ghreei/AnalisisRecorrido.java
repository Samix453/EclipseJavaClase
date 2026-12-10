package ghreei;

public class AnalisisRecorrido {

    public static int tramosNecesarios(int[] avances, int objetivo) {

        int acumulado = 0;
        int tramos = 0;
        int acumuladoAnterior = 0;

        for (int i = 0; i < avances.length; i++) {

            if (avances[i] == 0) {
                break;
            }

            if (avances[i] < 0) {
                // Las lecturas negativas deben ignorarse.
            	assert acumulado > acumuladoAnterior: "ERROR: Se estan restando";
            }
            
            acumuladoAnterior = acumulado;
            acumulado = acumulado + avances[i];
            tramos++;

            if (acumulado > objetivo) {
                return tramos;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] avances = {10,0,50};
        int objetivo = 10;

        int resultado = tramosNecesarios(avances, objetivo);
        System.out.println("TRAMOS=" + resultado);
    }
}


