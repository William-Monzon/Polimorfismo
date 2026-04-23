package polimorfismo.ejercicio9;

public class Guitarra extends Instrumento { // Clase hija de Instrumento

	@Override
	public void tocar() { // Método sobreescrito
		System.out.println("Tocando la Guitarra");
	}

}
