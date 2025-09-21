package ejerciciosT1pt2;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Act17 {

	public static void main(String[] args) {

		String contraseñaTeclado;

		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce una contraseña que contenga 1 letra mayus, 1 número y 5 caracteres mínimo: ");
		//patrón donde se busca un mínimo 1 letra mayúscula, 1 número y 5 caracteres cuales sean
		Pattern patron = Pattern.compile("(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{7,}");

		while (!teclado.hasNext(patron)) teclado.next();
		contraseñaTeclado = teclado.next(patron);
		System.out.println("La contraseña cumple con los requisitos: " + contraseñaTeclado);	
		
		teclado.close();

	}

}
