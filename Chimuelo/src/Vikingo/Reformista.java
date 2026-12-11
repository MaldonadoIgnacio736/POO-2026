package Vikingo;

public class Reformista extends Vikingo {

	public Reformista(int edad, int peso, int nivelEmpatia, int nivelTibieza, int capacidadMontarDragones) {
		super(edad, peso, nivelEmpatia, nivelTibieza, capacidadMontarDragones);
	}

	public void montarDragonesR() {
		capacidadMontarDragones = (100 - peso - edad);
	}
	
	public void empatiaReformista() {
		nivelEmpatia = (nivelTibieza / 2);
	}
}
