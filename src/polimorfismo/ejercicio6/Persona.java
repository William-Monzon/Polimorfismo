package polimorfismo.ejercicio6;

public class Persona { // Clase padre
	private String nombre;
	private int edad;

	public Persona(String nombre, int edad) {
		super();
		this.nombre = nombre;
		setEdad(edad); // Llamada del setter en el constructor
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		if (edad < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: edad inválida!");
		}
		this.edad = edad;
	}

	public void presentarse() {
		System.out.println("Nombre: " + this.nombre + "\nEdad: " + this.edad);
	}

	@Override
	public String toString() {
		return "Persona [" + (nombre != null ? "nombre=" + nombre + ", " : "") + "edad=" + edad + "]";
	}

}
