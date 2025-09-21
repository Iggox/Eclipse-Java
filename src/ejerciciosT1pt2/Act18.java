package ejerciciosT1pt2;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Act18 {

	public static void main(String[] args) {
		
		String contraseñaTeclado;
		String repetirContraseña;

		Scanner teclado = new Scanner(System.in);
		System.out.println("Introduce una contraseña que contenga 1 letra mayus, 1 número y 5 caracteres mínimo: ");
		//patrón donde se busca un mínimo 1 letra mayúscula, 1 número y 5 caracteres cuales sean
		Pattern patron = Pattern.compile("(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d]{7,}");

		while (!teclado.hasNext(patron)) teclado.next();
		contraseñaTeclado = teclado.next(patron);
//		System.out.println("Contraseña: " + contraseñaTeclado);
		
		System.out.println("Introduce la contraseña nuevamente:");
		while (!teclado.hasNext(patron)) teclado.next();
		repetirContraseña = teclado.next(patron);
//		System.out.println("Contraseña: " + repetirContraseña);
		
		//.equals se usa para comprobar si es el mismo valor de datos en vez de == que es para el mismo objeto
		if(contraseñaTeclado.equals(repetirContraseña)){
			System.out.println("Las contraseñas coinciden.");
		} else {
			System.out.println("Las contraseñas no coinciden");
		}
		teclado.close();
		
		
	}

}
