package ejerciciosT1pt2;

import java.util.Scanner;

public class Act15 {

	public static void main(String[] args) {

		Scanner teclado = new Scanner(System.in);
		double radioTeclado;
		
		System.out.print("Introduce el radio del círculo: ");
		while (!teclado.hasNextDouble()) teclado.next();
		radioTeclado = teclado.nextDouble();
		teclado.close();
		
		double Area = Math.PI * Math.pow(radioTeclado, 2);
		double areaRedondeada = (Math.round(Area * 1000) / 1000.0);
		
		double perimetro = radioTeclado * 2; 
		double perimetroRedondeada = (Math.round(perimetro * 1000) / 1000.0);
		
//		System.out.println(Area);
		System.out.println("El area de un círculo con radio " + radioTeclado + " es " + areaRedondeada + " cm cuadrados.");
		System.out.println("El diametro es " + perimetroRedondeada + " cm.");
		
		double volumen = (4.0 / 3.0) * Math.PI * Math.pow(radioTeclado, 3);
		double volumenRedondeado = (Math.round(volumen * 1000) / 1000.0);
		
//		System.out.println(volumen);
		System.out.println("El volumen de la esfera con un radio de " + radioTeclado + " es " + volumenRedondeado + " cm cúbicos.");
		
	}
}
