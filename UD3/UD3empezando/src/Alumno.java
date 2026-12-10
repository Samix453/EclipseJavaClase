public class Alumno {

	String nombre;
	int edad;
	double nota;

	public Alumno(String nombreAlumno, int edadAlumno, double notaAlumno) {
		nombre = nombreAlumno;
		edad = edadAlumno;
		nota = notaAlumno;

	}

	public void imprimirDatos() {
		System.out.println("Nombre: " + nombre);
		System.out.println("Edad: " + edad);
		System.out.println("Notas: "+ nota);
	}
	
}