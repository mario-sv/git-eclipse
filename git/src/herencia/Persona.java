package herencia;

public class Persona {

	double estatura;
	String nombre;
	int edad;

	Persona() {
	}

	Persona(double estatura, String nombre, int edad) {
		this.estatura = estatura;
		this.nombre = nombre;
		this.edad = edad;

	}

	public void mostrarDatos() {
		String Datos = nombre + " " + edad + " años" + " " + estatura + " centímetros";
		System.out.println("Los datos almacenados de empleado son: " + Datos);
	}
}
