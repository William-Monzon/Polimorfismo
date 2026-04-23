package polimorfismo.ejercicio2;

public class Rectangulo extends Figura { // Clase hija de Figura
	private double base;
	private double altura;

	public Rectangulo(double base, double altura) {
		super();
		setBase(base); // Ingreso del setter en el constructor
		setAltura(altura); // Llamada del setter en el constructor
	}

	public double getBase() {
		return base;
	}

	public void setBase(double base) {
		if (base < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: valor inválido!");
		}
		this.base = base;
	}

	public double getAltura() {
		if (altura < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: valor inválido!");
		}
		return altura;
	}

	public void setAltura(double altura) {
		this.altura = altura;
	}

	@Override
	public double area() { // Método sobreescrito
		return this.base * this.altura;
	}

	@Override
	public String toString() {
		return "Rectangulo [base=" + base + ", altura=" + altura + "]";
	}

}
