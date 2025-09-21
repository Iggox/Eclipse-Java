package ejerciciosT1pt3;

public class Act20 {

	public static void main(String[] args) {
		
		//algunos caracteres son de control, por lo cual no son reflejados en consola
        for (int i=0; i<256; i++)
        {
            char c = (char)i;
            System.out.println(i + " => " + c);
        }

	}

}
