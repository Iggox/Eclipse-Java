package ejerciciosT1;

import java.util.Scanner;

public class Act3 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		System.out.print("Introduce un número: ");
		
		//mientras que lo introducido en el teclado NO (signo !) pueda ser interpretado como un int, seguirá pidiendo un valor
		//los metodos "hasNextXXX no avanzan pasado un input, se usa el .next para poder ciclar o algo así
		while (!teclado.hasNextInt()) teclado.next();
		
		int num1Teclado = teclado.nextInt();
		
		System.out.print("Introduce otro número: ");
		while (!teclado.hasNextInt()) teclado.next();
		int num2Teclado = teclado.nextInt();
		int resultadoNums = num1Teclado + num2Teclado;
		System.out.println("La suma de ambos números es: " + resultadoNums);
		teclado.close();
	}

}
