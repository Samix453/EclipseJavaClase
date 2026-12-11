
public class vehiculo {
	private String matricula;
	private String modelo;
	private double litrosPor100km;
	private double combustibleRest;
	private double  kmTotales;
	
	public vehiculo(String matricula, String modelo, double litrosPor100km, double combustibleRest, double kmTotales) {
		this.matricula = matricula;
		this.modelo = modelo;
		this.litrosPor100km = litrosPor100km;
		this.combustibleRest = combustibleRest;
		this.kmTotales = kmTotales;
	}
	// gets
	public String getMatricula(){
		return this.matricula;
	}
	
	public String getModelo(){
		return this.modelo;
	}
	
	public double getLitrosPor100km() {
		return this.litrosPor100km;
	}
	
	public double getCombustiblerest() {
		return this.combustibleRest;
	}
	
	public double getKmTotales() {
		return this.kmTotales;
	}
	
	// sets
	public void setMatricula(String matricula){
		this.matricula = matricula;
	}
	
	public void setModelo(String modelo){
		this.modelo = modelo;
	}
	
	public void setLitrosPor100km(double litrosPor100km) {
		this.litrosPor100km = litrosPor100km;
	}
	
	public void setCombustiblerest(int combustibleRest) {
		this.combustibleRest = combustibleRest;
	}
	
	public void setKmTotales(int kmTotales) {
		this.kmTotales = kmTotales;
	}
	
	//metodo repostar
	public void repostar(double combustible) {
		this.combustibleRest += combustible;
	}
	
	public boolean realizarViaje(double distanciaViaje) {
		double combustibleNecesario = (distanciaViaje/100)*litrosPor100km;
		
		if(combustibleNecesario>this.combustibleRest) {
			System.out.println("El viaje no se pude hacer niga");
			return false;
		} else {
			System.out.println("El viaje es posible");
			this.combustibleRest -=combustibleNecesario;
			this.kmTotales += distanciaViaje;
			return true;
		}
	}
}


/**Cada vehículo debe permitir, como mínimo, las siguientes operaciones:
 intentar realizar un viaje de una distancia determinada.
*/



