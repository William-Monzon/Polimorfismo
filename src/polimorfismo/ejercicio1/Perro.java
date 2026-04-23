package polimorfismo.ejercicio1;

public class Perro extends Animal { // Clase hija de Animal
	private String raza;

	public Perro(String nombre, String raza) {
		super(nombre);
		this.raza = raza;
	}

	public String getRaza() {
		return raza;
	}

	public void setRaza(String raza) {
		this.raza = raza;
	}

	@Override
	public void hacerSonido() { // Método sobreescrito
		System.out.println("El perro ladra");
	}

	@Override
	public String toString() {
		return "Perro [raza=" + raza + ", getNombre()=" + getNombre() + ", toString()=" + super.toString()
				+ ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}

}
