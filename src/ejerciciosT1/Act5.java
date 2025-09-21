package ejerciciosT1;

import java.util.Scanner;

public class Act5 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		int num1Teclado;
		int num2Teclado;
		
		do {
		System.out.print("Introduce un número: ");
		while (!teclado.hasNextInt()) teclado.next();
		num1Teclado = teclado.nextInt();
		
		System.out.print("Introduce otro número: ");
		while (!teclado.hasNextInt()) teclado.next();
		num2Teclado = teclado.nextInt();
		if (num1Teclado != num2Teclado) {
			System.out.println("Introduce dos números iguales");
		}
		System.out.println("");
		} while (num1Teclado != num2Teclado);
		
		teclado.close();
		System.out.println("Bien! Los números " + num1Teclado + " y " + num2Teclado + " son iguales");
		
	}

}
