package ejerciciosT1pt3;

import java.util.ArrayList;
import java.util.Scanner;

public class Act26 {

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
		
		establecerNotas(notasTeclado, notasSuspensos, notasAprobados, notasNotables, notasSobresalientesYMatricula);
		
		System.out.println("Suspensos totales: " + notasSuspensos.size());
		System.out.println("Aprobados totales: " + notasAprobados.size());
		System.out.println("Notables totales: " + notasNotables.size());
		System.out.println("Sobresalientes y matrículas totales: " + notasSobresalientesYMatricula.size());
		
	}
	
	
	static void establecerNotas(ArrayList<Float>listaNotas, ArrayList<Float>suspensos, ArrayList<Float>aprobados, ArrayList<Float>notables, ArrayList<Float>sobresYmat) {
		
		for (int i = 0; i < listaNotas.size(); i++) {
			if(listaNotas.get(i) < 5.0f) {
				suspensos.add(listaNotas.get(i));
				
			} else if (listaNotas.get(i) >= 5.0f && listaNotas.get(i) < 7.0f) {
				aprobados.add(listaNotas.get(i));
				
			} else if (listaNotas.get(i) >= 7.0f && listaNotas.get(i) < 9.0f) {
				notables.add(listaNotas.get(i));
				
			} else if (listaNotas.get(i) >= 9.0f) {
				sobresYmat.add(listaNotas.get(i));
				
			}
		}
	}

}
