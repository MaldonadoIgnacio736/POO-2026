package Vikingo;

public class Subversivos extends Vikingo {

	public Subversivos(int edad, int peso, int nivelEmpatia, int nivelTibieza, int capacidadMontarDragones) {
		super(edad, peso, 100, nivelTibieza, capacidadMontarDragones);
	}
	
	public void montarDragonesS() {
		capacidadMontarDragones = (peso * edad);
	}
}