package Vikingo;

public class Conservadores extends Vikingo {

	public Conservadores(int edad, int peso) {
		super(edad, peso);
	}
	// @Override marca que la hija redefine un método del padre.
	
	@Override
	public int getEmpatia() { return 0; }
	   
	@Override
	public int capacidadMontar() { return 100 - peso; }
	    
}
