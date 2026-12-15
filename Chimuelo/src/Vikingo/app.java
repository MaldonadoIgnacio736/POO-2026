package Vikingo;

public class app {

	public static void main(String[] args) {
		Aldea aldea = new Aldea();
		aldea.agregar(new Conservador(40, 90));   // empatía 0
		aldea.agregar(new Subversivo(25, 80));    // empatía 100
		Vikingo r = new Reformista(30, 60, 40);   // empatía 20
		aldea.agregar(r);
		System.out.println("Empatía total: " + aldea.empatiaTotal());  // 120
		System.out.println("¿Despierta a Chimuelo? " + aldea.despiertaIra()); // false
		System.out.println("Capacidad del reformista: " + r.capacidadMontar()); // 10
	}

}
