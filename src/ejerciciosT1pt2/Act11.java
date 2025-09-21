package ejerciciosT1pt2;

import java.util.Scanner;

public class Act11 {

	public static void main(String[] args) {
		
		
		int dniTeclado;
		Scanner teclado = new Scanner(System.in);
		System.out.print("Introduce un DNI sin letra: ");
		while (!teclado.hasNextInt()) teclado.next();
		dniTeclado = teclado.nextInt();
		String dniTecladoCompleto = Integer.toString(dniTeclado);
		dniTecladoCompleto = dniTecladoCompleto + "A";
		System.out.println("Su DNI es " + dniTecladoCompleto);
		teclado.close();
	}

}
