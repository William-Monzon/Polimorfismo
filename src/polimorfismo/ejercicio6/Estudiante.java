package polimorfismo.ejercicio6;

public class Estudiante extends Persona { // Clase hija de Persona
	private String carnet;
	private String carrera;

	public Estudiante(String nombre, int edad, String carnet, String carrera) {
		super(nombre, edad);
		this.carnet = carnet;
		this.carrera = carrera;
	}

	public String getCarnet() {
		return carnet;
	}

	public void setCarnet(String carnet) {
		this.carnet = carnet;
	}

	public String getCarrera() {
		return carrera;
	}

	public void setCarrera(String carrera) {
		this.carrera = carrera;
	}

	@Override
	public void presentarse() { // Método sobreescrito
		System.out.println("Estudiante: " + this.getNombre() + "\nEdad: " + this.getEdad() + "\nCarnet: " + this.carnet
				+ "\nCarrera: " + this.carrera);
	}

	@Override
	public String toString() {
		return "Estudiante [" + (carnet != null ? "carnet=" + carnet + ", " : "")
				+ (carrera != null ? "carrera=" + carrera + ", " : "")
				+ (getNombre() != null ? "getNombre()=" + getNombre() : "") + "]";
	}

}
