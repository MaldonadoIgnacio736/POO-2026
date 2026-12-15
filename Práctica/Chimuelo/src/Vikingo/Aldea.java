package Vikingo;

import java.util.ArrayList;

public class Aldea {
	private ArrayList<Vikingo> Vikingos = new ArrayList<>();
	
	 public void agregar(Vikingo v) {
	        vikingos.add(v);
	    }
	 
	 public int empatiaTotal() {
	        int total = 0;
	        for (Vikingo v : vikingos) {   // "para cada v en la lista"
	            total += v.getEmpatia();   // Java elige la versión según el tipo real
	        }
	        return total;
	    }
	 
	  public boolean despiertaIra() {
	        return empatiaTotal() == 0;
	    }
	}
	
	
}
