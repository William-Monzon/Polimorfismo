package polimorfismo.ejercicio3;

public class Vendedor extends Empleado {
	private double comision;

	public Vendedor(String nombre, double comision) {
		super(nombre);
		setComision(comision); // Llamada del setter en el constructor
	}

	public double getComision() {
		return comision;
	}

	public void setComision(double comision) {
		if (comision < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: valor inválido!");
		}
		this.comision = comision;
	}

	@Override
	public void resumen() { // Método sobreescrito
		System.out.println("Vendedor: " + this.getNombre() + "\nComisión: Q." + this.comision);
	}

	@Override
	public String toString() {
		return "Vendedor [comision=" + comision + ", " + (getNombre() != null ? "getNombre()=" + getNombre() : "")
				+ "]";
	}

}
