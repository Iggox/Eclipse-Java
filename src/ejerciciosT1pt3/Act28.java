package ejerciciosT1pt3;

import java.util.ArrayList;

public class Act28 {

	public static void main(String[] args) {
		
		ArrayList<vehiculo> vehiculos = new ArrayList<vehiculo>();
		
		vehiculo veh1 = new vehiculo("coche", "Toyota", "Corolla");
		vehiculo veh2 = new vehiculo("coche", "Volkswagen", "Golf");
		vehiculo veh3 = new vehiculo("coche", "Nissan", "Altima");
		vehiculo veh4 = new vehiculo("moto", "Honda", "Africa Twin");
		vehiculo veh5 = new vehiculo("moto", "Yamaha", "Teneré");
		
		vehiculos.add(veh1);
		vehiculos.add(veh2);
		vehiculos.add(veh3);
		vehiculos.add(veh4);
		vehiculos.add(veh5);
		
		for (int i = 0; i < vehiculos.size(); i++) {
			vehiculos.get(i).mostrarDatos();
			System.out.println("");
		}
	}
}

