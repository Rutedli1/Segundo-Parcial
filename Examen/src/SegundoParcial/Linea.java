package SegundoParcial;

import java.util.Arrays;

public class Linea {
	 public String color;
	 public Persona[] filaPersonas;
	 public Cabina[] cabinas;
	 int cantidadCabinas;

	 @Override
	public String toString() {
		return "Linea [color=" + color + ", filaPersonas=" + Arrays.toString(filaPersonas) + ", cabinas="
				+ Arrays.toString(cabinas) + ", cantidadCabinas=" + cantidadCabinas + "]";
	}
	public Linea(String color) {
	     this.color = color;
	     this.filaPersonas = new Persona[200];
	     this.cabinas = new Cabina[50];
	     this.cantidadCabinas = 0;
	 }
	 public boolean agregarPersona(Persona p) {
	     for (int i = 0; i < filaPersonas.length; i++) {
	         if (filaPersonas[i] == null) {
	             filaPersonas[i] = p;
	             return true;
	         }
	     }
	     return false;
	 }

	 public boolean agregarCabina(int nroCab) {
	     if (cantidadCabinas >= cabinas.length) return false;
	     cabinas[cantidadCabinas++] = new Cabina(nroCab);
	     return true;
	 }

	 public Cabina buscarCabinaPorNumero(int nro) {
	     for (int i = 0; i < cantidadCabinas; i++) {
	         if (cabinas[i] != null && cabinas[i].nroCabina == nro) return cabinas[i];
	     }
	     return null;
	 }

	 public Persona sacarPrimeraDeFila() {
	     for (int i = 0; i < filaPersonas.length; i++) {
	         if (filaPersonas[i] != null) {
	             Persona p = filaPersonas[i];
	             filaPersonas[i] = null;
	             for (int j = i; j < filaPersonas.length - 1; j++) filaPersonas[j] = filaPersonas[j+1];
	             filaPersonas[filaPersonas.length - 1] = null;
	             return p;
	         }
	     }
	     return null;
	 }
	}
