package polimorfismo.ejercicio4;

public class CuentaAhorro extends Cuenta { // Clase hija de Cuenta
	private double tasa;

	public CuentaAhorro(double saldo, double tasa) {
		super(saldo);
		setTasa(tasa); // Ingreso del setter en el constructor
	}

	public double getTasa() {
		return tasa;
	}

	public void setTasa(double tasa) {
		if (tasa < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: tasa inválida!");
		}
		this.tasa = tasa;
	}

	@Override
	public void depositar(double monto) { // Método sobreescrito
		if (monto > 0) {
			double interes = monto * this.tasa;
			double deposito = monto + interes;
			this.saldo += deposito;
			System.out.println("Saldo con deposito: Q." + this.getSaldo());
		}
	}

	@Override
	public String toString() {
		return "CuentaAhorro [tasa=" + tasa + ", saldo=" + saldo + "]";
	}

}
