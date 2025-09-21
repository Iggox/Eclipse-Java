package ejerciciosT1pt3;

import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Act24 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		String numeroTecladoString;
		int numeroTecladoInt;
		Random random = new Random();
		//obtener un numero entre 0-9 y se le suma 1 para estar en el rango deseado
		int numeroAleatorio = random.nextInt(10);
		numeroAleatorio++;
		
		Pattern patron = Pattern.compile("[1-9]|10");
		
//		System.out.println(numeroAleatorio);
		
		System.out.print("Introduce un número del 1 al 10: ");
		while (!teclado.hasNext(patron)) teclado.next();
		numeroTecladoString = teclado.next(patron);
		numeroTecladoInt = Integer.parseInt(numeroTecladoString);
		
		if(numeroTecladoInt == numeroAleatorio) {
			System.out.println("¡Felicidades, acertaste!");
		} else {
			System.out.println("¡Mala suerte! El número era " + numeroAleatorio);
		}

		
		teclado.close();
	}

}
