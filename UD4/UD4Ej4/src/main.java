
public class main {

	public static void main(String[] args) {
		
		vehiculo v1 = new vehiculo("6767HU", "niga 4u", 2.2, 100, 70000);
		vehiculo v2 = new vehiculo("f4f342", "Seat Leon", 2.2, 100, 70000);
		vehiculo v3 = new vehiculo("1234ABC", "Toyota Corola", 5.5, 40.0, 32000.0);
		
		boolean viajePosible = v3.realizarViaje(300);
		mostrarMenu();
		
	}
	
	public static void mostrarMenu() {
		System.out.println("-11111");
		System.out.println("-22222");
	}

}
