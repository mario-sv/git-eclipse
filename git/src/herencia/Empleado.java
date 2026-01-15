package herencia;

public class Empleado extends Persona {

	double salario;

	Empleado() {
	}

//double estatura, String nombre, int edad
	Empleado(double estatura, String nombre, int edad, double salario) {

		super(estatura, nombre, edad);
		this.salario = salario;
	}

	public void mostrarDatos() {
		super.mostrarDatos();
		System.out.println("Los datos del salario registrado son: " + this.salario + " €");
	}
}
