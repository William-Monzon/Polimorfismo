package polimorfismo.ejercicio10;

public class TrabajadorPorHora extends Trabajador { // Clase hija de Trabajador
	private int horasTrabajadas;
	private double pagoPorHora;

	public TrabajadorPorHora(String nombre, int horasTrabajadas, double pagoPorHora) {
		super(nombre);
		setHorasTrabajadas(horasTrabajadas); // Llamada del setter en el constructor
		setPagoPorHora(pagoPorHora); // Llamada del setter en el constructor
	}

	public int getHorasTrabajadas() {
		return horasTrabajadas;
	}

	public void setHorasTrabajadas(int horasTrabajadas) {
		if (horasTrabajadas < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: horas inválidas!");
		}
		this.horasTrabajadas = horasTrabajadas;
	}

	public double getPagoPorHora() {
		return pagoPorHora;
	}

	public void setPagoPorHora(double pagoPorHora) {
		if (pagoPorHora < 0) { // Validadción del setter
			throw new IllegalArgumentException("Error: pago inválido!");
		}
		this.pagoPorHora = pagoPorHora;
	}

	@Override
	public double calcularPago() { // Método sobreescrito
		return this.horasTrabajadas * this.pagoPorHora;
	}

	@Override
	public String toString() {
		return "TrabajadorPorHora [horasTrabajadas=" + horasTrabajadas + ", pagoPorHora=" + pagoPorHora + ", "
				+ (getNombre() != null ? "getNombre()=" + getNombre() : "") + "]";
	}

}
