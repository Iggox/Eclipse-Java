package ejerciciosT1;

import java.util.Scanner;

public class Act8 {

	public static void main(String[] args) {
		
		int[] arrayMesNum = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
		
		String[] arrayMesNombre = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
				"Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
		
		int numTeclado;
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Introduce el número de un mes: ");
		while (!teclado.hasNextInt()) teclado.next();
		numTeclado = teclado.nextInt();
		teclado.close();
		
		if(numTeclado < 13) {
			for (int i = 0; i < arrayMesNum.length; i++) {
				if(numTeclado == arrayMesNum[i]) {
					System.out.println("El número " + numTeclado + " corresponde al mes de " + arrayMesNombre[i]);
				}
			}
			
		} else {
			System.out.println("Error: el número es mayor a la cantidad de meses.");
		}

		
		
	}

}
