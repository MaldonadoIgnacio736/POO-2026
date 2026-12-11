package Vikingo;

public class Conservadores extends Vikingo {

	public Conservadores(int edad, int peso, int nivelEmpatia, int nivelTibieza, int capacidadMontarDragones) {
		super(edad, peso, 0, nivelTibieza, capacidadMontarDragones);
	}
	
	public void montarDragonesC() {
		capacidadMontarDragones = (100 - peso);
	} 
}
