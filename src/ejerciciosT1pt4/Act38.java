package ejerciciosT1pt4;

import java.util.Scanner;

public class Act38 {

	public static void main(String[] args) {

		long startTime = System.currentTimeMillis();
		
		intervaloNumeros();
		
		long endTime = System.currentTimeMillis();
		
		long duration = (endTime - startTime);
		
		System.out.println("La duración del proceso fue de " + duration + " milisegundos.");
	}
	
	public static void intervaloNumeros() {
		
		Scanner teclado = new Scanner(System.in);
		int numTeclado1;
		int numTeclado2;
		int auxiliar = 0;
		
		System.out.println("Se comprobarán si los números entre los dos números dados por el usuario son primos o no");
		System.out.println("Introduce un número: ");
		while (!teclado.hasNextInt()) teclado.next();
		numTeclado1 = teclado.nextInt();

		System.out.println("Introduce otro número: ");
		while (!teclado.hasNextInt()) teclado.next();
		numTeclado2 = teclado.nextInt();
		
		System.out.println("");
		if(numTeclado2 < numTeclado1) {
			auxiliar = numTeclado2;
			numTeclado2 = numTeclado1;
			numTeclado1 = auxiliar;
		}
		
		for (int i = numTeclado1; i <= numTeclado2; i++) {
			if(i > 1) {
				esPrimo(i);
			} else {
				System.out.println("El número " + i + " no es primo");
			}
		}
		
		teclado.close();
	}
	
	public static void esPrimo(int numero) {
        boolean isPrime = true;
		for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println("El número " + numero + " ES primo");
        } else {
            System.out.println("El número " + numero + " no es primo");

        }
	}
}
