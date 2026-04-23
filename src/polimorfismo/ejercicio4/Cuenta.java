package polimorfismo.ejercicio4;

public class Cuenta { // Clase padre
	protected double saldo;

	public Cuenta(double saldo) {
		super();
		setSaldo(saldo); // Ingreso del setter en el constructor
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		if (saldo < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: saldo inválido!");
		}
		this.saldo = saldo;
	}

	public void depositar(double monto) {
		if (monto > 0) {
			this.saldo += monto;
			System.out.println("El saldo es: Q." + this.saldo);
		}
	}

	@Override
	public String toString() {
		return "Cuenta [saldo=" + saldo + "]";
	}

}
