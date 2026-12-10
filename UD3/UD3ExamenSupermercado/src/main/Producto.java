package main;

public class Producto {
	private String nombre;
	private int precioCentimos;
	private int stock;
	private int vendidos;

	public Producto(String nombre, int precioCentimos, int stock) {
		this.nombre = nombre;
		this.precioCentimos = precioCentimos;
		this.stock = stock;
		this.vendidos = 0;
	}

	public String getNombre() {
		return nombre;
	}

	public int getPrecioCentimos() {
		return precioCentimos;
	}

	public int getStock() {
		return stock;
	}

	public int getVendidos() {
		return vendidos;
	}

	// Precondición: cantidad positiva y no superior al stock.
	public void vender(int cantidad) {
		stock -= cantidad;
		vendidos += cantidad;
	}
}
