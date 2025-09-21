package ejerciciosT1pt2;

//import java.text.DecimalFormat;
import java.util.Scanner;

public class Act13 {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		double gradosTeclado;
		
		System.out.print("Introduce un número en grados centígrados: ");
		while (!teclado.hasNextDouble()) teclado.next();
		gradosTeclado = teclado.nextDouble();
		teclado.close();

		double conversionFahrenheit = (gradosTeclado * 9 / 5) + 32;
		 
		double conversionRedondeada = (Math.round(conversionFahrenheit * 10) / 10.0);
		
//		System.out.printf("%.1f" + "\n" , conversionFahrenheit);

//		DecimalFormat dFormatter = new DecimalFormat("0.0");
//		String formatted = dFormatter.format(conversionFahrenheit);
//		System.out.println (formatted);
		
		System.out.println( gradosTeclado + " grados celsius equivalen a " + conversionRedondeada + " grados Fahrenheit.");
	}

}
