import java.util.Random;

public class main {

    public static void main(String[] args) {
        Random random = new Random();
        StringBuilder informe = new StringBuilder();
        
        //variables ligma
        Marcador jugador1 = new Marcador(0);
        Marcador jugador2 = new Marcador(0);
        Marcador jugador3 = new Marcador(0);

        for (int ronda = 1; ronda <= 5; ronda++) {

            int puntosJ1 = generarPuntosRonda(random);
            jugador1.sumar(puntosJ1);
            int puntosJ2 = generarPuntosRonda(random);
            jugador2.sumar(puntosJ2);
            int puntosJ3 = generarPuntosRonda(random);
            jugador3.sumar(puntosJ3);

            informe.append("Ronda ").append(ronda).append(": ")
                   .append("J1 (+").append(puntosJ1).append(" -> ").append(jugador1.consultar()).append("), ")
                   .append("J2 (+").append(puntosJ2).append(" -> ").append(jugador2.consultar()).append("), ")
                   .append("J3 (+").append(puntosJ3).append(" -> ").append(jugador3.consultar()).append(")\n");
        }

        System.out.println("=== INFORME DE RONDAS ===");
        System.out.print(informe.toString());

        // Muestra las tres puntuaciones finales
        int totalJ1 = jugador1.consultar();
        int totalJ2 = jugador2.consultar();
        int totalJ3 = jugador3.consultar();

        System.out.println("");
        System.out.println("PUNTUACIONES FINALES");
        System.out.println("Jugador 1: " + totalJ1 + " puntos");
        System.out.println("Jugador 2: " + totalJ2 + " puntos");
        System.out.println("Jugador 3: " + totalJ3 + " puntos");

        int maximaPuntuacion = Math.max(totalJ1, Math.max(totalJ2, totalJ3));

        System.out.println("");
        System.out.println("=== GANADOR CON " + maximaPuntuacion + " PUNTOS ===");
        if (totalJ1 == maximaPuntuacion) {
            System.out.println("- Jugador 1");
        }
        if (totalJ2 == maximaPuntuacion) {
            System.out.println("- Jugador 2");
        }
        if (totalJ3 == maximaPuntuacion) {
            System.out.println("- Jugador 3");
        }
    }

    //Método propio static que recibe el Random y devuelve los puntos de una ronda
    public static int generarPuntosRonda(Random random) {
        return random.nextInt(10) + 1;
    }
}

