package ejerciciosT1pt3;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;

public class Act21 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		ArrayList<String> listaNombres = new ArrayList<String>();
		String nombreTeclado;
		int aux = 1;
		
		//nombres con un minimo de 3 letras
		Pattern patron = Pattern.compile("[a-zA-Z]{3,}");
		
		do {
		System.out.print("Introduce un nombre: ");
		while (!teclado.hasNext(patron)) teclado.next();
		nombreTeclado = teclado.next(patron);
		listaNombres.add(nombreTeclado);
		} while (listaNombres.size() < 5);
		
		for (int i = 0; i < listaNombres.size(); i++) {
			System.out.println("Nombre nº" + aux + ": " + listaNombres.get(i));
			aux++;
		}
		
		teclado.close();
	}

}
