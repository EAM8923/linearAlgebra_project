package sistema;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import nucleo.*;

public class Solucion {
	private final TipoSolucion tipo;
	private final Vector valores;
	private final List<Paso> pasos;

	public Solucion(TipoSolucion tipo, Vector valores, List<Paso> pasos) {
		if(tipo == null) {
			throw new IllegalArgumentException("El tipo de solución no puede ser nulo");
		}
		//Sin solución no hay valores; en los demás casos sí deben existir
		if(tipo == TipoSolucion.SIN_SOLUCION && valores != null) {
			throw new IllegalArgumentException("Un sistema sin solución no tiene valores");
		}
		if(tipo != TipoSolucion.SIN_SOLUCION && valores == null) {
			throw new IllegalArgumentException("Se requieren los valores de la solución");
		}
		this.tipo = tipo;
		this.valores = (valores == null) ? null : valores.clone();
		this.pasos = (pasos == null) ? new ArrayList<>() : new ArrayList<>(pasos);
	}

	public TipoSolucion getTipo() {
		return tipo;
	}

	//Devuelve una copia; es null cuando el sistema no tiene solución
	public Vector getValores() {
		return (valores == null) ? null : valores.clone();
	}

	//Devuelve una copia de la lista para que nadie modifique los pasos desde afuera
	public List<Paso> getPasos() {
		return new ArrayList<>(pasos);
	}

	@Override
	public String toString() {
		switch(tipo) {
			case UNICA:
				return "Solución unica: x = " + valores;
			case INFINITA:
				return "Infinitas soluciones - Una solucion particular: x = " + valores;
			default:
				return "El sistema no tiene solucion";
		}
	}

	//Dos soluciones son iguales si tienen el mismo tipo y los mismos valores
	@Override
	public boolean equals(Object o) {
		if(this == o) {
			return true;
		}
		if(o == null || getClass() != o.getClass()) {
			return false;
		}
		Solucion otra = (Solucion) o;
		return tipo == otra.tipo && Objects.equals(valores, otra.valores);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(tipo);
	}

}