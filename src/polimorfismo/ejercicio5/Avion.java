package polimorfismo.ejercicio5;

public class Avion extends Transporte { // Clase hija de Transporte
	private String ruta;

	public Avion(int capacidad, String ruta) {
		super(capacidad);
		this.ruta = ruta;
	}

	public String getRuta() {
		return ruta;
	}

	public void setRuta(String ruta) {
		this.ruta = ruta;
	}

	@Override
	public void moverse() { // Método sobreescrito
		System.out.println("El Avión de la ruta " + this.ruta + " con capacidad de " + this.getCapacidad()
				+ " pasajeros despegó del aeropuerto.");
	}

	@Override
	public String toString() {
		return "Avion [" + (ruta != null ? "ruta=" + ruta + ", " : "") + "getCapacidad()=" + getCapacidad() + "]";
	}

}
