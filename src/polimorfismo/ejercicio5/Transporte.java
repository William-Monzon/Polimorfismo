package polimorfismo.ejercicio5;

public class Transporte { // Clase padre
	private int capacidad;

	public Transporte(int capacidad) {
		super();
		setCapacidad(capacidad); // Llamada del setter en el constructor
	}

	public int getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(int capacidad) {
		if (capacidad < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: capacidad inválida!");
		}
		this.capacidad = capacidad;
	}

	public void moverse() {
		System.out.println("El transporte que tiene una capacidad de " + this.capacidad + " pasajeros se mueve");
	}

	@Override
	public String toString() {
		return "Transporte [capacidad=" + capacidad + "]";
	}

}
