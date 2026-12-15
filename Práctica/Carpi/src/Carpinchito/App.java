package Carpinchito;

public class App {

	public static void main(String[] args) {
		 
		Nordelta nordelta = new Nordelta();
		
		CanastaMatera canastera = new CanastaMatera(100);
		
		Carpincho Juan = new Carpincho("Juan", 80, canastera);
		
		nordelta.agregar(Juan);
		
		System.out.println(Juan.tomaMate());

	}

}
