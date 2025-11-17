package SegundoParcial;

public class Persona {
	public String nombre;
	public int edad;
	public float pesoPersona;
	
	public Persona(String nombre, int edad, float pesoPersona) {
		this.nombre = nombre;
		this.edad = edad;
		this.pesoPersona = pesoPersona;
	}
	
	@Override
	public String toString() {
		return "Persona [nombre=" + nombre + ", edad=" + edad + ", peroPersona=" + pesoPersona + "]";
	}
}
