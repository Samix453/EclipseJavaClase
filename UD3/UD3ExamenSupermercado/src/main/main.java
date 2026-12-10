package main;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Random;

public class main {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		Random azar = new Random();
		// creamos los objetos con aura
		Producto Leche = new Producto("Leche", 120, 8);
		Producto Pan = new Producto("Pan", 85, 5);
		Producto Huevos = new Producto("huevos", 250, 6);
		Producto Arroz = new Producto("Arroz", 175, 4);

		CarritoCompra CarritoPresupuesto = new CarritoCompra(2000);

		String[] carrito = { "Leche", "Pan", "Huevos", "Arroz" };

		// variables y demas
		boolean bucle = true;
		int accion;
		int cantidad;
		int carritoInt = 0;
		Producto ProductoComprado;
		int lecheComp = 0;
		int precioLeche = 0;

		int panComp = 0;
		int precioPan = 0;

		int huevosComp = 0;
		int precioHuevos = 0;

		int arrozComp = 0;
		int precioArroz = 0;

		int precioTOTAL = 0;
		int rechazos = 0;

		while (bucle) { // comienzo while (bucle aura)=================================

			mostrarCatalogo(Leche, Pan, Huevos, Arroz, CarritoPresupuesto);
			try {
				accion = teclado.nextInt();
				System.out.print("¿Cuánto? ");
				cantidad = teclado.nextInt();

				switch (accion) {
				case 0: // FINNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNNN
					System.out.println("Saliendo del mercadona a por tu jorgeMovil...");
					System.out.println("---Resumen---");
					System.out.println("TOTAL_UNIDADES=" + carritoInt);
					precioTOTAL = precioLeche + precioPan + precioHuevos + precioArroz;
					System.out.println("TOTAL_CENTIMOS=" + precioTOTAL);
					System.out.println("PRESUPUESTO_RESTANTE=" + CarritoPresupuesto.getPresupuestoRestante());
					System.out.println("RECHAZOS=" + rechazos);
					bucle = false;

				case 1:
					ProductoComprado = Leche;
					carritoInt = anadirCarrito(ProductoComprado, CarritoPresupuesto.getPresupuestoRestante(),
							carritoInt, cantidad);
					lecheComp = +cantidad;
					precioLeche = Leche.getPrecioCentimos() * cantidad;

					break;
				case 2:
					ProductoComprado = Pan;
					carritoInt = anadirCarrito(ProductoComprado, CarritoPresupuesto.getPresupuestoRestante(),
							carritoInt, cantidad);
					panComp = +cantidad;
					precioPan = Pan.getPrecioCentimos() * cantidad;
					
					break;
				case 3:
					ProductoComprado = Huevos;
					carritoInt = anadirCarrito(ProductoComprado, CarritoPresupuesto.getPresupuestoRestante(),
							carritoInt, cantidad);
					huevosComp = +cantidad;
					precioHuevos = Huevos.getPrecioCentimos() * cantidad;
					
					break;
				case 4:
					ProductoComprado = Arroz;
					carritoInt = anadirCarrito(ProductoComprado, CarritoPresupuesto.getPresupuestoRestante(),
							carritoInt, cantidad);
					arrozComp = +cantidad; // cantidad total (creo eh)
					precioArroz = Arroz.getPrecioCentimos() * cantidad; // precio total
					
					break;
				}
			} catch (InputMismatchException e) {
				System.out.println("RECHAZADO=CANTIDAD_INVALIDA");
				accion = 0;
				cantidad = 0;
				rechazos += 1;
			} catch (IllegalArgumentException e) {
				System.out.println("RECHAZADO=" + e.getMessage());
				rechazos =+ 1;
			}
		} // ============================================================================
	}

	// A. Mostrar el catalogo
	public static int mostrarCatalogo(Producto Prod1, Producto Prod2, Producto Prod3, Producto Prod4,
			CarritoCompra Presupuesto) {
		System.out.println("==Mercadona===Stock==");
		System.out.println("| 1. Leche  |->" + Prod1.getStock() + " " + Prod1.getPrecioCentimos() + " cents");
		System.out.println("| 2. pan    |->" + Prod2.getStock() + " " + Prod2.getPrecioCentimos() + " cents");
		System.out.println("| 3. huevos |->" + Prod3.getStock() + " " + Prod3.getPrecioCentimos() + " cents");
		System.out.println("| 4. Arroz  |->" + Prod4.getStock() + " " + Prod4.getPrecioCentimos() + " cents");
		System.out.println("| 0. Salir  |");
		System.out.println("Presupuesto: " + Presupuesto.getPresupuestoRestante());
		return 0;
	}

	// añadir producto al carrito
	public static int anadirCarrito(Producto Producto, int Presupuesto, int carrito, int cantidad) {
		Producto.vender(cantidad);
		if (Producto.getStock() < 0) {
			throw new IllegalArgumentException("STOCK_INSUFICIENTE");
		} else if (Producto.getStock() > Presupuesto) {
			throw new IllegalArgumentException("PRESUPUESTO_INSUFICIENTE");
		} else {
			carrito = carrito + cantidad;
		}
		return carrito;
	}

}
