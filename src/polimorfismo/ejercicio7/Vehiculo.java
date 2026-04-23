package polimorfismo.ejercicio7;

public class Vehiculo { // Clase padre
	private String marca;
	private int velocidad;

	public Vehiculo(String marca, int velocidad) {
		super();
		this.marca = marca;
		setVelocidad(velocidad); // Ingreso del setter en el constructor
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getVelocidad() {
		return velocidad;
	}

	public void setVelocidad(int velocidad) {
		if (velocidad < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: velocidad inválida!");
		}
		this.velocidad = velocidad;
	}

	public void encender() {
		System.out.println("El vehículo encendió");

	}

	@Override
	public String toString() {
		return "Vehiculo [" + (marca != null ? "marca=" + marca + ", " : "") + "velocidad=" + velocidad + "]";
	}
}
