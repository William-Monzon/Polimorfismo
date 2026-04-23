package polimorfismo.ejercicio10;

public class Trabajador { // Case padre
	private String nombre;

	public Trabajador(String nombre) {
		super();
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double calcularPago() {
		return 0;
	}

	@Override
	public String toString() {
		return "Trabajador [" + (nombre != null ? "nombre=" + nombre : "") + "]";
	}

}
