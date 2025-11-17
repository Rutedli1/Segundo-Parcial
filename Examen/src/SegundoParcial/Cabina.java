package SegundoParcial;

import java.util.Arrays;

public class Cabina {
	public int nroCabina;
	public Persona[] personasAbordo;

	@Override
	public String toString() {
		return "Cabina [nroCabina=" + nroCabina + ", personasAbordo=" + Arrays.toString(personasAbordo) + "]";
	}

	public Cabina(int nroCabina) {
		this.nroCabina = nroCabina;
		this.personasAbordo = new Persona[10];
	}

	public boolean agregarPersona(Persona p) {
	   int count = 0;
	   float pesoTotal = 0f;
	   for (int i = 0; i < personasAbordo.length; i++) {
	       if (personasAbordo[i] != null) {
	           count++;
	           pesoTotal += personasAbordo[i].pesoPersona;
	       }
	   }
	   if (count >= 10) return false;
	
	   if (pesoTotal + p.pesoPersona > 850.0f) return false;
	
	   for (int i = 0; i < personasAbordo.length; i++) {
	       if (personasAbordo[i] == null) {
	           personasAbordo[i] = p;
	           return true;
	       }
	   }
	   return false;
	}
	
	public int cantidadPersonas() {
	   int c = 0;
	   for (Persona x : personasAbordo) if (x != null) c++;
	   return c;
	}
	
	public float pesoTotal() {
	   float s = 0f;
	   for (Persona x : personasAbordo) if (x != null) s += x.pesoPersona;
	   return s;
	}
}
