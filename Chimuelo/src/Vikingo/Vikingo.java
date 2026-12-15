package Vikingo;

// abstract significa que Vikingo no se puede crear directamente. Solo existen conservadores, reformistas y subversivos.
public abstract class Vikingo {
	protected int edad;
    protected int peso;
    
    public Vikingo(int edad, int peso) {
        this.edad = edad;
        this.peso = peso;
    }
    public abstract int getEmpatia();      // cada tipo la calcula distinto
    public abstract int capacidadMontar(); // cada tipo la calcula distinto
    
    public boolean puedeMontar() {
        return capacidadMontar() > 70;     // igual para todos
    }
}
