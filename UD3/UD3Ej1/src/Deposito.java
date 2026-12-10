
public class Deposito {
	double litros;
	
	public Deposito (double litrosIniciales) {
		litros = litrosIniciales;
	}
	
	public double anadirCantidad (double cantidad) {
		litros = litros + cantidad;
		
		return cantidad;
	}
	
	
}
