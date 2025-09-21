package ejerciciosT1pt4;

import java.util.ArrayList;
import java.util.Scanner;

public class Act36 {

	public static void main(String[] args) {

		Scanner teclado = new Scanner(System.in);
		int numTeclado;
		ArrayList<Integer> numeros = new ArrayList<Integer>();

		
		for (int i = 0; i < 5; i++) {
			System.out.println("Introduce un número: ");
			while (!teclado.hasNextInt()) teclado.next();
			numTeclado = teclado.nextInt();
			numeros.add(numTeclado);
		}
		calculosNumeros(numeros);
		teclado.close();
		System.out.println("");
	}
	
	public static void calculosNumeros(ArrayList<Integer>lista) {
		int auxiliar;
		int sumaTotal = 0;
			
		System.out.println("Lista original: ");
		for (int i = 0; i < lista.size(); i++) {
			System.out.printf(lista.get(i) + " ");
		}
		System.out.println("");
		
		//se van comprobando los lugares. primero se empieza desde el lugar 0. si el num del lugar 0 es menor que el lugar 0+1,0+2, etc
		//se irán intercambiando los números para que el más grande esté en el lugar 0, entonces se pasa a luagr 1, y así iterando hasta ordenar
		//de mayor a menor
		for (int i = 0; i < lista.size(); i++) {
			for (int j = i+1; j < lista.size(); j++) {
				if(lista.get(j) > lista.get(i)) {
					auxiliar = lista.get(i);
					lista.set(i, lista.get(j));
					lista.set(j, auxiliar);
				}
			}
		}
		
		System.out.println("Lista ordenada de mayor a menor: ");
		for (int i = 0; i < lista.size(); i++) {
			System.out.printf(lista.get(i) + " ");
			sumaTotal += lista.get(i);
		}
		System.out.println("");
		System.out.println("La suma total de la lista es: " + sumaTotal);

	}

}
