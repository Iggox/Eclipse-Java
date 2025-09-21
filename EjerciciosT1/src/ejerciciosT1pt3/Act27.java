package ejerciciosT1pt3;

import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Act27 {

	public static void main(String[] args) {
		
		String dniTeclado;
		Scanner teclado = new Scanner(System.in);
		Pattern patron = Pattern.compile("[0-9]{8}");

		
		
		System.out.print("Introduce un DNI sin letra: ");
		while (!teclado.hasNext(patron)) teclado.next();
		dniTeclado = teclado.next(patron);
	
		System.out.println("Su DNI es " + establecerLetra(dniTeclado));
		teclado.close();
	}
	
	static String establecerLetra(String param) {
		Random random = new Random();
		//genera numero del 0 al 25, entonces se le suma 65 para lograr una letra mayúscula entre la A a la Z
		int codigoASCII = random.nextInt(26);
		codigoASCII = codigoASCII + 65;
		char letraASCII = (char)codigoASCII;
		return param + letraASCII;
	}

}
