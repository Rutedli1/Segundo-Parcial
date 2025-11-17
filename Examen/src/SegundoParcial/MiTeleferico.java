package SegundoParcial;

import java.util.Arrays;

public class MiTeleferico {
	 public Linea[] lineas;
	 public float cantidadIngresos; 
	
	 @Override
	public String toString() {
		return "MiTeleferico [lineas=" + Arrays.toString(lineas) + ", cantidadIngresos=" + cantidadIngresos + "]";
	}

	public MiTeleferico() {
	     this.lineas = new Linea[10];
	     this.cantidadIngresos = 0f;
	 }
	
	 public boolean agregarLinea(Linea l) {
	     for (int i = 0; i < lineas.length; i++) {
	         if (lineas[i] == null) {
	             lineas[i] = l;
	             return true;
	         }
	     }
	     return false;
	 }
	
	 public Linea buscarLinea(String color) {
	     for (Linea l : lineas) if (l != null && l.color.equalsIgnoreCase(color)) return l;
	     return null;
	 }
	
	 public boolean agregarPersonaFila(Persona p, String colorLinea) {
	     Linea l = buscarLinea(colorLinea);
	     if (l == null) return false;
	     return l.agregarPersona(p);
	 }
	
	 public boolean agregarPrimeraPersonaACabina(int nroX, String colorLinea) {
	     Linea l = buscarLinea(colorLinea);
	     if (l == null) return false;
	     Cabina c = l.buscarCabinaPorNumero(nroX);
	     if (c == null) return false;
	     Persona p = l.sacarPrimeraDeFila();
	     if (p == null) return false; 
	     boolean ok = c.agregarPersona(p);
	     if (!ok) {
	         for (int i = l.filaPersonas.length - 1; i > 0; i--) l.filaPersonas[i] = l.filaPersonas[i-1];
	         l.filaPersonas[0] = p;
	     }
	     return ok;
	 }
	 public boolean verificarCabinas() {
	     boolean todasOk = true;
	     for (Linea l : lineas) {
	         if (l == null) continue;
	         for (int i = 0; i < l.cantidadCabinas; i++) {
	             Cabina c = l.cabinas[i];
	             if (c == null) continue;
	             if (c.cantidadPersonas() > 10) {
	                 System.out.println("Linea " + l.color + " - cabina " + c.nroCabina + " tiene >10 personas");
	                 todasOk = false;
	             }
	             if (c.pesoTotal() > 850.0f) {
	                 System.out.println("Linea " + l.color + " - cabina " + c.nroCabina + " excede 850 kg (peso="
	                                    + c.pesoTotal() + ")");
	                 todasOk = false;
	             }
	         }
	     }
	     return todasOk;
	 }
	
	 public double calcularIngresoTotal() {
	     double total = 0.0;
	     for (Linea l : lineas) {
	         if (l == null) continue;
	         for (int i = 0; i < l.cantidadCabinas; i++) {
	             Cabina c = l.cabinas[i];
	             if (c == null) continue;
	             for (Persona p : c.personasAbordo) {
	                 if (p == null) continue;
	                 if (p.edad < 25 || p.edad > 60) total += 1.5; 
	                 else total += 3.0;
	             }
	         }
	     }
	     this.cantidadIngresos = (float) total;
	     return total;
	 }
	
	
	 public Linea lineaConMasIngresoSoloRegular() {
	     Linea mejor = null;
	     double mejorIngreso = -1;
	     for (Linea l : lineas) {
	         if (l == null) continue;
	         double ingresoLinea = 0;
	         for (int i = 0; i < l.cantidadCabinas; i++) {
	             Cabina c = l.cabinas[i];
	             if (c == null) continue;
	             for (Persona p : c.personasAbordo) {
	                 if (p == null) continue;
	                 if (p.edad >= 25 && p.edad <= 60) ingresoLinea += 3.0;
	             }
	         }
	         if (ingresoLinea > mejorIngreso) {
	             mejorIngreso = ingresoLinea;
	             mejor = l;
	         }
	     }
	     return mejor;
	 }
}
