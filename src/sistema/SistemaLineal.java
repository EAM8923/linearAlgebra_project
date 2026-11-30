package sistema;

import java.util.Objects;

import configuracion.Configuracion;
import excepciones.*;
import nucleo.*;

public class SistemaLineal {
	private final Matriz coeficientes;
	private final Vector terminos;

	public SistemaLineal(Matriz coeficientes, Vector terminos) {
		if(coeficientes == null || terminos == null) {
			throw new IllegalArgumentException("La matriz y el vector no pueden ser nulos");
		}
		if(coeficientes.getFilas() != terminos.tam()) {
			throw new DimensionesIncompatiblesExcepcion("La matriz tiene " + coeficientes.getFilas()
					+ " filas y el vector tiene " + terminos.tam() + " valores");
		}
		this.coeficientes = coeficientes.clone();
		this.terminos = terminos.clone();
	}

	public Matriz getCoeficientes() {
		return coeficientes.clone();
	}

	public Vector getTerminos() {
		return terminos.clone();
	}

	//Resuelve Ax = b con Gauss-Jordan sobre la matriz aumentada [A | b]
	public Solucion resolver() {
		double tol = Configuracion.obtenerInstancia().getTolerancia();
		int m = coeficientes.getFilas();
		int n = coeficientes.getColumnas();

		// Armar [A | b]
		Matriz aumentada = new Matriz(m, n + 1);
		for(int i=0; i<m; i++) {
			for(int j=0; j<n; j++) {
				aumentada.set(i, j, coeficientes.get(i, j));
			}
			aumentada.set(i, n, terminos.get(i));
		}

		// Reducir 
		Matriz reducida = aumentada.escalonadaReducida();

		// Clasificar: buscar el pivote de cada fila entre las columnas de A
		double[] valores = new double[n];
		int pivotes = 0;
		for(int i=0; i<m; i++) {
			int columnaPivote = -1;
			for(int j=0; j<n && columnaPivote == -1; j++) {
				if(Math.abs(reducida.get(i, j)) > tol) {
					columnaPivote = j;
				}
			}
			if(columnaPivote == -1) {
				//Fila de ceros en A: si el termino no es cero, es 0 = algo, sin solucion
				if(Math.abs(reducida.get(i, n)) > tol) {
					return new Solucion(TipoSolucion.SIN_SOLUCION, null, aumentada.getPasos());
				}
			}else {
				valores[columnaPivote] = reducida.get(i, n);
				pivotes++;
			}
		}

		// Con menos pivotes que incógnitas quedan variables libres (se toman como 0)
		TipoSolucion tipo = (pivotes < n) ? TipoSolucion.INFINITA : TipoSolucion.UNICA;
		return new Solucion(tipo, new Vector(valores), aumentada.getPasos());
	}

	//Muestra el sistema como ecuaciones, una por línea
	@Override
	public String toString() {
	    int decimales = Configuracion.obtenerInstancia().getDecimales();
	    String formato = "%." + decimales + "f";
	    StringBuilder sb = new StringBuilder();

	    for (int i = 0; i < coeficientes.getFilas(); i++) {
	        if (i > 0) {
	            sb.append("\n");
	        }
	        for (int j = 0; j < coeficientes.getColumnas(); j++) {
	            if (j > 0) {
	                sb.append(" + ");
	            }
	            sb.append(String.format(formato, coeficientes.get(i, j))).append("x").append(j + 1);
	        }
	        sb.append(" = ").append(String.format(formato, terminos.get(i)));
	    }
	    return sb.toString();
	}

	@Override
	public boolean equals(Object o) {
		if(this == o) {
			return true;
		}
		if(o == null || getClass() != o.getClass()) {
			return false;
		}
		SistemaLineal otro = (SistemaLineal) o;
		return coeficientes.equals(otro.coeficientes) && terminos.equals(otro.terminos);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(coeficientes.getFilas(), coeficientes.getColumnas(), terminos.tam());
	}

}