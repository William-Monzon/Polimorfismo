package polimorfismo;

import java.util.Scanner;
// Importo todos los paquestes y clases para poder instanciarlos en el main
import polimorfismo.ejercicio1.Animal;
import polimorfismo.ejercicio1.Perro;
import polimorfismo.ejercicio10.Trabajador;
import polimorfismo.ejercicio10.TrabajadorPorHora;
import polimorfismo.ejercicio2.Figura;
import polimorfismo.ejercicio2.Rectangulo;
import polimorfismo.ejercicio3.Empleado;
import polimorfismo.ejercicio3.Vendedor;
import polimorfismo.ejercicio4.Cuenta;
import polimorfismo.ejercicio4.CuentaAhorro;
import polimorfismo.ejercicio5.Avion;
import polimorfismo.ejercicio5.Transporte;
import polimorfismo.ejercicio6.Estudiante;
import polimorfismo.ejercicio6.Persona;
import polimorfismo.ejercicio7.Motocicleta;
import polimorfismo.ejercicio7.Vehiculo;
import polimorfismo.ejercicio8.Producto;
import polimorfismo.ejercicio8.ProductoDigital;
import polimorfismo.ejercicio9.Guitarra;
import polimorfismo.ejercicio9.Instrumento;

public class Main {

	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {

		int opcion;
		do { // Menú de opciones para elegir el ejercicio
			System.out.println("---Polimorfismo---");
			System.out.println("1. Ejercicio 1");
			System.out.println("2. Ejercicio 2");
			System.out.println("3. Ejercicio 3");
			System.out.println("4. Ejercicio 4");
			System.out.println("5. Ejercicio 5");
			System.out.println("6. Ejercicio 6");
			System.out.println("7. Ejercicio 7");
			System.out.println("8. Ejercicio 8");
			System.out.println("9. Ejercicio 9");
			System.out.println("10. Ejercicio 10");
			System.out.println("11. Salir");
			opcion = pedirEntero("Ingrese la opción: ");
			sc.nextLine();
			pausar();
			switch(opcion) {
			case 1: 
				ejercicio1();
				pausar();
				break;
			case 2:
				ejercicio2();
				pausar();
				break;
			case 3: 
				ejercicio3();
				pausar();
				break;
			case 4: 
				ejercicio4();
				pausar();
				break;
			case 5: 
				ejercicio5();
				pausar();
				break;
			case 6:
				ejercicio6();
				pausar();
				break;
			case 7: 
				ejercicio7();
				pausar();
				break;
			case 8: 
				ejercicio8();
				pausar();
				break;
			case 9: 
				ejercicio9();
				pausar();
				break;
			case 10: 
				ejercicio10();
				pausar();
				break;
			case 11:
				System.out.println("Salir");
				break;
			default: System.out.println("Usted ingreso una opción inválida!");
			}
		}while(opcion!=11);	
		sc.close();
	}
	// Método para pedir un entero
	public static int pedirEntero(String mensaje) {
		System.out.print(mensaje);
		return sc.nextInt();
	}
	// Método para hacer una pausa en la terminal
	public static void pausar() {
		System.out.println("\nPresione Enter para continuar...");
		sc.nextLine();
	}
	// Clase Animal y Perro
	public static void ejercicio1() {
		Animal perro = new Perro("Tommy", "Pastor Alemán"); //Referencia de tipo Animal y objeto de tipo Perro
		perro.hacerSonido(); //Lamada del método hacer sonido()
	}
	// Clase Figura y Rectángulo
	public static void ejercicio2() {
		Figura rectangulo = new Rectangulo(7,9); //Referencia de tipo Figura y objeto de tipo Rectangulo
		System.out.println("El área del rectangulo es: " + rectangulo.area()); //Llamada del método area()
	}
	// Clase Empleado y Vendedor 
	public static void ejercicio3() {
		Empleado vendedor = new Vendedor("José Valladares", 1200.00); //Referencia de tipo Empleado y objeto de tipo de Vendedor
		vendedor.resumen(); //Llamada del método resumen()
	}
	// Clase Cuenta y Cuenta Ahorro
	public static void ejercicio4() {
		Cuenta cuenta = new CuentaAhorro(4000.00, 0.05); //Referncia de tipo Cuenta y objeto de tipo CuentaAhorro
		System.out.println("Saldo inicial: Q." + cuenta.getSaldo());
		cuenta.depositar(800.00); //Llamada del método depositar()
	}
	// Clase Transporte y Avión
	public static void ejercicio5() {
		Transporte avion = new Avion(90, "Japón"); //Referencia de tipo Transporte y objeto de tipo Avion
		avion.moverse(); //Llamada del método moverse()
	}
	// Clase Persona y Estudiante
	public static void ejercicio6() {
		Persona estudiante = new Estudiante("William Monzón", 20, "0905-25-16590", "Ingeniería en Sistemas"); //Referencia de tipo Persona y objeto de tipo Estudiante
		estudiante.presentarse(); //Llamada del método presentarse()
	}
	// Clase Vehículo y Motocicleta
	public static void ejercicio7() {
		Vehiculo moto = new Motocicleta("Honda", 250, 600); //Referencia de tipo Vehiculo y objeto de tipo Motocicleta
		moto.encender(); //Llamada del método encender()
	}
	// Clase Producto y Producto Digital
	public static void ejercicio8() {
		Producto producto = new ProductoDigital(43, "Memoria-RAM", 1400.00, 8, 3); //Referencia de tipo Producto y objeto de tipo ProductoDigital
		producto.mostrarDescripcion(); //Llamada del método mostrarDescripcion()
	} 
	// Instrumento y Guitarra
	public static void ejercicio9() {
		Instrumento guitarra = new Guitarra(); //Referencia de tipo Instrumento y objeto de tipo Guitarra
		guitarra.tocar(); //Llamada del método tocar()
	}
	// Trabajor y Trabajador por Hora
	public static void ejercicio10() {
		Trabajador trabajador = new TrabajadorPorHora("Carlos Contreras", 10, 40); //Referencia de tipo Trabajador y objeto de tipo TrabajadorPorHora
		System.out.println("Nombre: " + trabajador.getNombre() + "\nPago por dia: Q." + trabajador.calcularPago()); //Llamada al método calcularPago()
	}
}
