package Carpinchito;

public class Carpincho {
	
	protected String nombre;
	protected int indiceAgrado;
	Canasta C;
	
	public Carpincho(String nombre,int indiceAgrado, Canasta c) {
		this.nombre = nombre;
		this.indiceAgrado = indiceAgrado;
		this.C = C;
	}

	public boolean tomaMate() {
		if (indiceAgrado > 80 && C.nivelCache() == 100) {
			return true;
		} else return false;
	}
}
