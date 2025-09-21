package ejerciciosT1pt2;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Act16 {

	public static void main(String[] args) {
		;
		String fechaTeclado;
		Scanner teclado = new Scanner(System.in);
		int sumaTotal = 0;
		int resultado = 0;
		
		//patrón para limitar la fecha a introducir
		Pattern patron = Pattern.compile("(0[1-9]|[12][0-9]|3[01])-(0[1-9]|1[0,1,2])-(19\\d{2}|20[0-2][0-5])");
		
		
		System.out.print("Introduce tu fecha de nacimiento (ejemplo: 01-01-1999) :  ");
		
		//se usa el patrón para identificar si lo introducido es válido o no
		while (!teclado.hasNext(patron)) teclado.next();
		fechaTeclado = teclado.next(patron);
		System.out.println("Fecha de nacimiento: " + fechaTeclado);
		teclado.close();
		
		//se le sacan los guiones a la fecha y se guardan las partes en un array
		String[] fechaCompleta = fechaTeclado.split("-") ;
		
		//se suman las partes para tener un solo string, y se parsea de string a int
		fechaCompleta[0] = fechaCompleta[0] + fechaCompleta[1] + fechaCompleta[2];
		int conversion = Integer.parseInt(fechaCompleta[0]);
		

		//mientras que el número sea mayor a 0, se dividirá y sumará el módulo
		while (conversion > 0) {
			sumaTotal += conversion % 10;
		    conversion = conversion / 10;
		}
		
		System.out.println("Suma total de los números de la fecha: " + sumaTotal);
		
		if (sumaTotal > 31) {
			resultado += sumaTotal % 10;
			sumaTotal = sumaTotal / 10;
			resultado += sumaTotal;
			System.out.println("Número de la suerte: " + resultado);
		} else {
			System.out.println("Número de la suerte: " + sumaTotal);
		}
		
		
	}

}
