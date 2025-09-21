package ejerciciosT1pt2;

import java.util.Scanner;

public class Act10 {

	public static void main(String[] args) {
		String[] arrayMesNombre = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
				"Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
		
		int numTeclado;
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Introduce el número de un mes: ");
		while (!teclado.hasNextInt()) teclado.next();
		numTeclado = teclado.nextInt();
		if(numTeclado > 12) {
			System.out.println("Error: el número es mayor a la cantidad de meses.");
			
			do {
				System.out.print("Introduce un número de mes correcto porfavor: ");
				while (!teclado.hasNextInt()) teclado.next();
				numTeclado = teclado.nextInt();
			} while (numTeclado > 12);
		} 
			
		teclado.close();
		
		switch (numTeclado) {
			case 1:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 2:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 3:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);;
				break;
			case 4:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 5:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 6:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 7:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 8:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 9:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 10:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 11:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			case 12:
				System.out.println("El mes es " + arrayMesNombre[numTeclado-1]);
				break;
			}

	}

}
