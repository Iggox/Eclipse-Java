package ejerciciosT1pt3;

public class vehiculo {
		
		String tipo, marca, modelo;

		public vehiculo(String tipo, String marca, String modelo) {
			super();
			this.tipo = tipo;
			this.marca = marca;
			this.modelo = modelo;
		}
		
		public void mostrarDatos() {
			System.out.println("Tipo de vehículo: " + this.tipo);
			System.out.println("Marca: " + this.marca);
			System.out.println("Modelo: " + this.modelo);
	}
}
