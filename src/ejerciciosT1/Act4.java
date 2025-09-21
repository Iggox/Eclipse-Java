package ejerciciosT1;

import java.util.Scanner;

public class Act4 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		System.out.print("Introduce un número: ");
		while (!teclado.hasNextInt()) teclado.next();
		int num1Teclado = teclado.nextInt();
		
		System.out.print("Introduce otro número: ");
		while (!teclado.hasNextInt()) teclado.next();
		int num2Teclado = teclado.nextInt();
		teclado.close();
		
		if (num1Teclado > num2Teclado) {
			System.out.println("El número " + num1Teclado + " es mayor que " + num2Teclado);
			
		} else if (num1Teclado == num2Teclado) {
			System.out.println("Los números " + num1Teclado + " y " + num2Teclado + " son iguales");
		} else {
			System.out.println("El número " + num2Teclado + " es mayor que " + num1Teclado);
		}
	}

}
