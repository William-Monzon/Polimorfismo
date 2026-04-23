package polimorfismo.ejercicio8;

public class Producto { // Clase padre

	private String nombre;
	private double precio;

	public Producto(String nombre, double precio) {
		super();
		this.nombre = nombre;
		setPrecio(precio); // Llamada del setter en el constructor
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		if (precio < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: precio inválido!");
		}
		this.precio = precio;
	}

	public void mostrarDescripcion() {
		System.out.println("Nombre Producto: " + this.nombre + "\nPrecio: Q." + this.precio);
	}

	@Override
	public String toString() {
		return "Producto [" + (nombre != null ? "nombre=" + nombre + ", " : "") + "precio=" + precio + "]";
	}

}
