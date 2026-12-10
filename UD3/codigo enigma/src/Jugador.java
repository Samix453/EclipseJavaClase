
public class Jugador {
	//estados jugador:
		private String nombre;
		private int puntos;
		private int aciertos;

		//objeto jugador
		public Jugador(String nombreInicial) {
			nombre = nombreInicial;
			puntos = 0;
			aciertos = 0;
		}
		public void sumarPuntos(int cantidad) {
			puntos += cantidad;
		}
		public void registrarAcierto() {
			aciertos++;
		}
		public String consultarNombre() {
			return nombre;
			
		}
		public int consultarPuntos() {
			return puntos;
			
		}
		public int consultarAciertos(){
			return aciertos;
			
		}
}
