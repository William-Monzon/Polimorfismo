package polimorfismo.ejercicio1;

public class Animal { // Clase padre
	private String nombre;

	public Animal(String nombre) {
		super();
		this.nombre = nombre;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void hacerSonido() {
		System.out.println("El animal hace sonido");
	}

	@Override
	public String toString() {
		return "Animal [nombre=" + nombre + "]";
	}

}
