package Vikingo;

public class Reformista extends Vikingo {
    private int tibieza;
    
    public Reformista(int edad, int peso, int tibieza) {
        super(edad, peso);
        this.tibieza = tibieza;
    }
    
    //@Override marca que la hija redefine un método del padre.
    @Override
    public int getEmpatia() { return tibieza / 2; }
    @Override
    public int capacidadMontar() { return 100 - edad - peso; }
}