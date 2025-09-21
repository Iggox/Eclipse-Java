package ejerciciosT1;

import java.util.Scanner;
import java.util.ArrayList; 

public class Act6 {

	public static void main(String[] args) {
		
		
		Scanner teclado = new Scanner(System.in);
		int num1Teclado;
		int sumaTotal = 0;
		System.out.println("Introduce 5 números a sumar por favor.");
		
		ArrayList<Integer> numsTeclado = new ArrayList<Integer>();
		int sumaTotalArrayL = 0;
				
		
		for(int i = 0; i < 5; i++) {
			System.out.print("Número: ");
			while (!teclado.hasNextInt()) teclado.next();
			num1Teclado = teclado.nextInt();
			sumaTotal += num1Teclado;
			
			
			numsTeclado.add(num1Teclado);
		}

		System.out.println("La suma de esos números es: " + sumaTotal);
		System.out.println("");
		
		for (int i = 0; i < numsTeclado.size(); i++) {
			sumaTotalArrayL += numsTeclado.get(i);
		}
		System.out.println(numsTeclado);
		System.out.println("La suma de esos números es: " + sumaTotalArrayL);

		teclado.close();
	}

}
