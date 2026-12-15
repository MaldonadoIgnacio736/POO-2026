package Carpinchito;

import java.util.ArrayList;

public class Nordelta {

	private ArrayList<Carpincho> Carpinchitos = new ArrayList<>();
	private ArrayList<Canasta> Canastitas = new ArrayList<>();
	
	public void agregar(Carpincho c) {
		Carpinchitos.add(c);
	}
	
	
	public int numeroTotalCache() {
		int total = 0;
		for(Carpincho c : Carpinchitos) {
			total += c.C.cache;
		}
		return total;
	} 
	
	public boolean estamosEnLaBristol() {
		int suma = 0;
		if (Canastitas.isEmpty()){
			return false;
		} else {
			for(Canasta C : Canastitas) {
				suma += numeroTotalCache();
			}
			
			int promedio = suma / Canastitas.size();
			return promedio > 80;
			
		}
	}
	
	public boolean yaNoSePuedeDescansarLaVista() {
		int cantidad = 0;
		for (Carpincho c : Carpinchitos) {
				if (c.tomaMate() == true) {
					cantidad ++;
			} if (cantidad > Carpinchitos.size() / 2) {
				return true;
			}
		}
		return false;
	}
}
