package polimorfismo.ejercicio7;

public class Motocicleta extends Vehiculo { // Clase hija de Vehiculo
	private int cilindrada;

	public Motocicleta(String marca, int velocidad, int cilindrada) {
		super(marca, velocidad);
		setCilindrada(cilindrada); // Ingreso del setter en el constructor
	}

	public int getCilindrada() {
		return cilindrada;
	}

	public void setCilindrada(int cilindrada) {
		if (cilindrada < 0) {
			throw new IllegalArgumentException("Error: valor inválido!");
		}
		this.cilindrada = cilindrada;
	}

	@Override
	public void encender() { // Método sobrescrito
		System.out.println("La moto de " + this.cilindrada + "cc marca " + this.getMarca() + " encendió");
	}

	@Override
	public String toString() {
		return "Motocicleta [cilindrada=" + cilindrada + ", "
				+ (getMarca() != null ? "getMarca()=" + getMarca() + ", " : "") + "getVelocidad()=" + getVelocidad()
				+ "]";
	}

}
