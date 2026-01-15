package herencia;

public class ppDemostracion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Persona p = new Persona();
		Empleado e = new Empleado();

		Empleado empleado1 = new Empleado(185, "Andrea", 18, 5000.0);
		empleado1.mostrarDatos();
		Persona persona1 = new Persona(165, "Juan", 21);
		persona1.mostrarDatos();
		System.out.println(" ahora muestro los datos que tiene el empleado e que no tiene valores asignados ");
		e.mostrarDatos();
		e.nombre = "Julio";
		e.edad = 30;
		e.estatura = 70.5;
		e.salario = 3000;
		System.out.println(" ahora tendre en e datos asignados");
		e.mostrarDatos();
	}

}
