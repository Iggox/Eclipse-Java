package ejerciciosT1pt4;

import java.util.ArrayList;

public class Act32 {

	public static void main(String[] args) {
		
		String[] nombresArray = {"Jose", "Beatriz", "Anna", "Rodrigo", "Dario", "Brian"};
		ArrayList<String> nombresList = new ArrayList<String>();
		
		for (int i = 0; i < nombresArray.length; i++) {
			System.out.println(nombresArray[i]);
			nombresList.add(nombresArray[i]);
		}
		System.out.println("");
		
		for (int i = 0; i < nombresList.size(); i++) {
			System.out.println(nombresList.get(i));
		}
	}

}
