package ejerciciosT1pt4;

import java.util.ArrayList;
import java.util.Scanner;

public class Act35 {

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
		
		teclado.close();
		System.out.println("El número más grande de la lista es el " + seleccionarMayor(numeros));
		
	}

	public static int seleccionarMayor(ArrayList<Integer>lista) {
		//ya que me pide que tengo que inicializar la variable, le doy el valor de la primera posición de la lista
		//, y ya comienzo por la segunda a comparar
		int numeroMayor = lista.get(0);
		for (int i = 1; i < lista.size(); i++) {
			if(numeroMayor < lista.get(i)) {
				numeroMayor = lista.get(i);
			}
		}
		return numeroMayor;
	}
	
}
