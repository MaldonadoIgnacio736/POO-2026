package Carpinchito;

public class CanastaSofisticada extends Canasta {
	
	private int litrosAguaMineral, gramosJamon;
	public CanastaSofisticada(int cache, int litrosAguaMineral, int gramosJamon) {
		super(cache);
		this.litrosAguaMineral = litrosAguaMineral;
		this.gramosJamon = gramosJamon;
	}	
	
	@Override
	public int nivelCache() { return 100 - (litrosAguaMineral * gramosJamon); }

}
