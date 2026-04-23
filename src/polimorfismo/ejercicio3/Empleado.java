package polimorfismo.ejercicio3;

public class Empleado { // Clase padre
	private String nombre;

	public Empleado(String nombre) {
		super();
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void resumen() {
		System.out.println("El empleado: " + this.nombre);
	}

	@Override
	public String toString() {
		return "Empleado [" + (nombre != null ? "nombre=" + nombre : "") + "]";
	}

}
