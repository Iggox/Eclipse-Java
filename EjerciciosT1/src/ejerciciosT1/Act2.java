package ejerciciosT1;

import java.util.Scanner;

public class Act2 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		System.out.print("Introduce tu nombre: ");
		String nombreTeclado = teclado.nextLine();
		System.out.println("Encantado de conocerte " + nombreTeclado);
		teclado.close();
	}

}
