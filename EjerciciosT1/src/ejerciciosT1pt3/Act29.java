package ejerciciosT1pt3;

import java.util.ArrayList;
import java.util.Scanner;

public class Act29 {

	public static void main(String[] args) {

		ArrayList<vehiculo> vehiculos = new ArrayList<vehiculo>();

		Scanner teclado = new Scanner(System.in);
		String tipo;
		String marca;
		String modelo;
		
		
		do {
			
			System.out.println("Introduce un tipo de vehículo: ");
				if(teclado.hasNext("0")) {
					break;
				}
			tipo = teclado.next();
			System.out.println("Introduce la marca: ");
			marca = teclado.next();
			System.out.println("Introduce el modelo: ");
			modelo = teclado.next();
			vehiculo nuevoVeh = new vehiculo(tipo, marca, modelo);
			System.out.println("Vehiculo creado y registrado.");
			System.out.println("Para salir, introduzca 0.");
			System.out.println("");
			vehiculos.add(nuevoVeh);
			
			
		} while(tipo != "0");
		
		for (int i = 0; i < vehiculos.size(); i++) {
			vehiculos.get(i).mostrarDatos();
			System.out.println("");
		}
		
		teclado.close();
		
	}

}
