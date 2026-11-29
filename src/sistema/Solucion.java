package sistema;

import java.util.ArrayList;
import java.util.List;

import nucleo.Paso;
import nucleo.Vector;

public class Solucion {
	private final TipoSolucion tipo;
	private final Vector valores;
	private final List<Paso> pasos;
	
	public Solucion(TipoSolucion tipo, Vector valores, List<Paso> pasos) {
		this.tipo = tipo;
		this.valores = (valores == null) ? null : valores.clone();
		this.pasos = new ArrayList<>(pasos);
	}

	public TipoSolucion getTipo() {
		return tipo;
	}

	public Vector getValores() {
		return valores;
	}

	public List<Paso> getPasos() {
		return pasos;
	}
	
	public String toString() {
		return null;
		
	}
	
	public boolean equals(Object o) {
		return false;
	}
}
