package ejerciciosT1pt2;

import java.util.ArrayList;
import java.util.Scanner;

public class Act12 {

	public static void main(String[] args) {
		
		ArrayList<Float> notasTeclado = new ArrayList<Float>();
		float notaTeclado;
		Scanner teclado = new Scanner(System.in);
		int auxiliar = 1;
		
		
		for (int i = 0; i < 10 ; i++) {
			
			System.out.print("Introduce nota nº" + auxiliar + ":  ");
			while (!teclado.hasNextFloat()) teclado.next();
			notaTeclado = teclado.nextFloat();
			
			if(notaTeclado > 10.0f) {
				do {
					System.out.print("Introduce una nota entre 0 y 10 por favor: ");
					while (!teclado.hasNextFloat()) teclado.next();
					notaTeclado = teclado.nextFloat();
				} while (notaTeclado > 10.0f);
			}
			
			notasTeclado.add(notaTeclado);
			auxiliar++;
		}
		teclado.close();
		
		
		ArrayList<Float> notasSuspensos = new ArrayList<Float>();
		ArrayList<Float> notasAprobados = new ArrayList<Float>();
		ArrayList<Float> notasNotables = new ArrayList<Float>();
		ArrayList<Float> notasSobresalientesYMatricula = new ArrayList<Float>();
		
		for (int i = 0; i < notasTeclado.size(); i++) {
			if(notasTeclado.get(i) < 5.0f) {
				notasSuspensos.add(notasTeclado.get(i));
				
			} else if (notasTeclado.get(i) >= 5.0f && notasTeclado.get(i) < 7.0f) {
				notasAprobados.add(notasTeclado.get(i));
				
			} else if (notasTeclado.get(i) >= 7.0f && notasTeclado.get(i) < 9.0f) {
				notasNotables.add(notasTeclado.get(i));
				
			} else if (notasTeclado.get(i) >= 9.0f) {
				notasSobresalientesYMatricula.add(notasTeclado.get(i));
				
			}
		}
		
		System.out.println("Suspensos totales: " + notasSuspensos.size());
		System.out.println("Aprobados totales: " + notasAprobados.size());
		System.out.println("Notables totales: " + notasNotables.size());
		System.out.println("Sobresalientes y matrículas totales: " + notasSobresalientesYMatricula.size());
		
		
	}

}
