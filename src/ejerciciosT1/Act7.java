package ejerciciosT1;

import java.util.Scanner;

public class Act7 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		int contador= 0;
		int num1Teclado;
		int sumaTotal = 0;
		System.out.println("Introduce 5 números a sumar por favor.");

		do{
			System.out.print("Número: ");
			while (!teclado.hasNextInt()) teclado.next();
			num1Teclado = teclado.nextInt();
			sumaTotal += num1Teclado;
			contador ++;
		} while (contador < 5);

		System.out.println("La suma de esos números es: " + sumaTotal);
		System.out.println("");
		//System.out.println(contador);

		teclado.close();
		
	}

}
