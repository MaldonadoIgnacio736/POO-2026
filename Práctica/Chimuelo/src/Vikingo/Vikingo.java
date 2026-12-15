package Vikingo;

public class Vikingo {

	protected int edad, peso;
	
	public Vikingo (int edad, int peso) {
		this.edad = edad;
		this.peso = peso;
		}
	
	public abstract int getEmpatia();      // cada tipo la calcula distinto
    public abstract int capacidadMontar(); // cada tipo la calcula distinto
    
    //abstract significa que Vikingo no se puede crear directamente. Solo existen conservadores, reformistas y subversivos.
	
	public boolean vikingoMontarDragon() {
		if (capacidadMontarDragones > 70) {
			return true;
		} else return false;
	}
	
	public void limiteMontarDragones() {
		if (capacidadMontarDragones > 100) { capacidadMontarDragones = 100;} 
	}
	
}
