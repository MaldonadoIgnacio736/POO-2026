package Carpinchito;

public abstract class Canasta {
	
	public int cache;
	
	public Canasta(int cache) {
		this.cache = cache;
	}
	
	public abstract int nivelCache();
}
