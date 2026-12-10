package main;

public class CarritoCompra {
	private int presupuestoInicial;
	private int totalCentimos;
	private int unidades;

	public CarritoCompra(int presupuestoInicial) {
		this.presupuestoInicial = presupuestoInicial;
		totalCentimos = 0;
		unidades = 0;
	}

	public int getTotalCentimos() {
		return totalCentimos;
	}

	public int getUnidades() {
		return unidades;
	}

	public int getPresupuestoRestante() {
		return presupuestoInicial - totalCentimos;
	}

	// Precondición: importe válido y no superior al presupuesto restante.
	public void registrarCompra(int importe, int cantidad) {
		totalCentimos += importe;
		unidades += cantidad;
	}
}
