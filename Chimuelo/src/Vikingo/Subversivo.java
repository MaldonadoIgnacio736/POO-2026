package Vikingo;

public class Subversivo extends Vikingo {
	
    public Subversivo(int edad, int peso) {
        super(edad, peso);
    }
    
    //@Override marca que la hija redefine un método del padre.
    @Override
    public int getEmpatia() { return 100; }
    @Override
    public int capacidadMontar() { return Math.min(100, peso * edad); }
    
    
}
