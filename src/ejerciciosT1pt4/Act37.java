package ejerciciosT1pt4;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Act37 {

	public static void main(String[] args) {
		
		mostrarNivelSalario();
	}

	public static void mostrarNivelSalario() {
		Scanner teclado = new Scanner(System.in);
		String nombreTeclado;
		Float numTeclado;
		Pattern patron = Pattern.compile("[a-zA-Z]{3,}");		
		
		System.out.println("Introduce tu nombre: ");
		while (!teclado.hasNext(patron)) teclado.next();
		nombreTeclado = teclado.next(patron);
		System.out.println("Introduce tus años de experiencia: ");
		while (!teclado.hasNextFloat()) teclado.next();
		numTeclado = teclado.nextFloat();
		System.out.println("");
		
		System.out.println("Nombre: " + nombreTeclado);
		if(numTeclado < 1.0) {
			System.out.println("Nivel: Desarrollador Junior L1");
			System.out.println("Salario: 15000-18000");
		} else if(numTeclado >= 1.0 && numTeclado < 3.0) {
			System.out.println("Nivel: Desarrollador Junior L2");
			System.out.println("Salario: 18000-22000");
		} else if(numTeclado >= 3.0 && numTeclado < 5.0) {
			System.out.println("Nivel: Desarrollador Senior L1");
			System.out.println("Salario: 22000-28000");
		} else if (numTeclado >= 5.0 && numTeclado < 8.0) {
			System.out.println("Nivel: Desarrollador Senior L2");
			System.out.println("Salario: 28000-36000");
		} else {
			System.out.println("Nivel: Analista / Arquitecto");
			System.out.println("Salario: a convenir en base a rol");
		}
		
		teclado.close();
	}
	
}
