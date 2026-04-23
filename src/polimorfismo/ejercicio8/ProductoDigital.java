package polimorfismo.ejercicio8;

public class ProductoDigital extends Producto { // Clase hija de Producto
	private int id;
	private double descuento;
	private int stock;

	public ProductoDigital(int id, String nombre, double precio, int stock, double descuento) {
		super(nombre, precio);
		this.id = id;
		setStock(stock); // Ingreso del setter en el constructor
		setDescuento(descuento); // Llamada del setter en el constructor
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		if (stock < 0) { // Validadicón del setter
			throw new IllegalArgumentException("Error: valor inválido!");
		}
		this.stock = stock;
	}

	public double getDescuento() {
		return descuento;
	}

	public void setDescuento(double descuento) {
		if (descuento < 0) { // Validación del setter
			throw new IllegalArgumentException("Error: valor inválido");
		}
		this.descuento = descuento;
	}

	@Override
	public void mostrarDescripcion() { // Método sobreescrito
		System.out.println("Producto No.: " + this.id + "\nNombre: " + this.getNombre() + "\nPrecio: Q."
				+ this.getPrecio() + "\nStock: " + this.stock + "\nDescuento: " + this.descuento + "%");
	}

	@Override
	public String toString() {
		return "ProductoDigital [id=" + id + ", descuento=" + descuento + ", stock=" + stock + ", "
				+ (getNombre() != null ? "getNombre()=" + getNombre() + ", " : "") + "getPrecio()=" + getPrecio() + "]";
	}

}
