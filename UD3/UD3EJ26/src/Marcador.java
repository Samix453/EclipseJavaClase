
public class Marcador {
	private int puntos;

	public Marcador(int iniciales) {
		puntos = iniciales;
	}

	public void sumar(int cantidad) {
		puntos += cantidad;
	}

	public int consultar() {
		return puntos;
	}
}