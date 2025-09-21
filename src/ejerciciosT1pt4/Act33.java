package ejerciciosT1pt4;

import java.util.Scanner;

public class Act33 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		int numTeclado;
		
		System.out.println("Introduce un número: ");
		while (!teclado.hasNextInt()) teclado.next();
		numTeclado = teclado.nextInt();
		
		System.out.println("La suma total de los pares desde 0 hasta " + numTeclado + " es " + sumarPares(numTeclado));
		
		teclado.close();
	}

	public static int sumarPares(int param) {
		int sumaTotal = 0;
		//resto de la división entre 2 = 0 quiere decir que es par, entonces se suma
		for (int i = 0; i <= param; i++) {
			if(i % 2 == 0) {
				sumaTotal += i;
			}
		}
		return sumaTotal;
	}
}
