package sistema;

import nucleo.Matriz;
import nucleo.Vector;

public class SistemaLineal {
	private final Matriz coeficientes;
	private final Vector terminos;
	
	public SistemaLineal(Matriz coeficientes, Vector terminos) {
		this.coeficientes = coeficientes.clone();
		this.terminos = terminos.clone();
	}

	public Matriz getCoeficientes() {
		return coeficientes;
	}

	public Vector getTerminos() {
		return terminos;
	}

	public Solucion resolver() {
		return null;
		
	}
	
	public String toString() {
		return null;
		
	}
	
	public boolean equals(Object o) {
		return false;
		
	}
}
