package ejerciciosT1pt4;

public class Act34 {

	public static void main(String[] args) {
		long factorial15 = 1L;
		for (int i = 1; i <= 15; i++) {
			factorial15 *= i;
		}
		System.out.println("El facotiral de 15 es " + factorial15);
	}

}
