package Vikingo;

public class Vikingo {

	protected int edad, peso, nivelEmpatia, nivelTibieza, capacidadMontarDragones;
	
	public Vikingo (int edad, int peso, int nivelEmpatia,int nivelTibieza,int capacidadMontarDragones) {
		this.edad = edad;
		this.peso = peso;
		this.nivelEmpatia = nivelEmpatia;
		this.nivelTibieza = nivelTibieza;
		this.capacidadMontarDragones = capacidadMontarDragones;
		}
	
	public boolean vikingoMontarDragon() {
		if (capacidadMontarDragones > 70) {
			return true;
		} else return false;
	}
	
	public void limiteMontarDragones() {
		if (capacidadMontarDragones > 100) { capacidadMontarDragones = 100;} 
	}
	
}
