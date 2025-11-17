package SegundoParcial;

public class App {

	public static void main(String[] args) {
		''
		System.out.println("ROBERTO CARLOS MAMANI VALERIANO");
	    MiTeleferico mt = new MiTeleferico();

	    Linea amarilla = new Linea("Amarillo");
	    amarilla.agregarCabina(1);
	    amarilla.agregarCabina(2); 

	    Linea roja = new Linea("Rojo");
	    roja.agregarCabina(1);

	    Linea verde = new Linea("Verde");
	    verde.agregarCabina(1);
	    verde.agregarCabina(11);

	    mt.agregarLinea(amarilla);
	    mt.agregarLinea(roja);
	    mt.agregarLinea(verde);
	    
	    mt.agregarPersonaFila(new Persona("Ana", 20, 60f), "Amarillo");
	    mt.agregarPersonaFila(new Persona("Luis", 30, 80f), "Verde");
	    mt.agregarPersonaFila(new Persona("Abuelo", 70, 70f), "Rojo");
	    mt.agregarPersonaFila(new Persona("Ramiro", 82, 67f), "Verde");

	    boolean exito = mt.agregarPrimeraPersonaACabina(1, "Amarillo");
	    System.out.println("Se añadió a cabina 1 en Amarillo? " + exito);

	    boolean exito1 = mt.agregarPrimeraPersonaACabina(1, "Rojo");
	    System.out.println("Se añadió a cabina 1 en Rojo? " + exito1);

	    boolean exito2 = mt.agregarPrimeraPersonaACabina(1, "Verde");
	    System.out.println("Se añadió a cabina 1 en Verde? " + exito2);

	    boolean exito3 = mt.agregarPrimeraPersonaACabina(11, "Verde");
	    System.out.println("Se añadió a cabina 11 en Verde? " + exito3); 

	    boolean todasOk = mt.verificarCabinas();
	    System.out.println("Todas las cabinas cumplen? " + todasOk);

	    double ingreso = mt.calcularIngresoTotal();
	    System.out.println("Ingreso total: " + ingreso + " Bs");

	    Linea mejor = mt.lineaConMasIngresoSoloRegular();
	    System.out.println("Linea con más ingreso regular: " + 
	                       (mejor == null ? "ninguna" : mejor.color));
	}

    
}
