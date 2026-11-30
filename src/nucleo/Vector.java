package nucleo;

import java.util.Locale;

import configuracion.Configuracion;
import excepciones.DimensionesIncompatiblesExcepcion;

public class Vector implements Cloneable{
	//Atributo
	private double[] datos;

	//Constructor
	//Crea un vector de ceros con la cantidad de componenetes indicada
	public Vector(int tam) {
		if(tam <= 0) {
			throw new IllegalArgumentException("El tamaño debe ser positivo");
		}
		this.datos = new double[tam];
		
	}
	
	//Crea un vector a partir de un arreglo
	public Vector(double[] datos) {
		if(datos == null || datos.length == 0) {
			throw new IllegalArgumentException("El arreglo no puede estar vacio o ser nulo");
		}
		this.datos = datos.clone();
	}

	//getters y setters
	public double get(int i) {
		validarIndice(i);
		return datos[i];
	}
	
	//Asignar un valor en la posición i
	public void set(int i, double valor) {
		validarIndice(i);
		datos[i] = valor;
	}
	public double[] getDatos() {
		return datos.clone();
	}
	
	//función auxiliar para validar el índice sea una posición válida del vector
	private void validarIndice(int i) {
		if(i<0 || i>=datos.length) {
			throw new IndexOutOfBoundsException("Posición "+i+ " fuera de un vector de tamaño: "+datos.length);
		}
	}

	public int tam() {
		return datos.length;
	}
	
	//Métodos con operaciones
	//Sumar componente y componente, se valida que tengan el mismo tamaño
	public Vector sumar(Vector v) {
		if(tam() != v.tam()) {
			throw new DimensionesIncompatiblesExcepcion("Para sumar los vectores deben cumplir con el mismo tamaño");
		}
		Vector resultado = new Vector(tam());
		for(int i=0; i<datos.length; i++) {
			resultado.datos[i] = this.datos[i] + v.datos[i];
		}
		return resultado;
	}
	
	//Se resta de componente a componente, y se verifica que se tenga el mismo tamaño
	public Vector restar(Vector v) {
		if(tam() != v.tam()) {
			throw new DimensionesIncompatiblesExcepcion("Para restar los vectores deben cumplir con el mismo tamaño");
		}
		Vector resultado = new Vector(tam());
		for(int i=0; i<datos.length; i++) {
			resultado.datos[i] = this.datos[i] - v.datos[i];
		}
		return resultado;
	}
	
	//Multiplica cada componente por una escalar
	public Vector escalar(double k) {
		Vector resultado = new Vector(tam());
		for(int i=0; i<datos.length; i++) {
			resultado.datos[i] = this.datos[i]*k;
		}
		return resultado;
	}
	
	//El producto punto es la suma de multiplicar cada componente con cada componente, se obtiene un solo valor
	public double productoPunto(Vector v) {
		if(tam() != v.tam()) {
			throw new DimensionesIncompatiblesExcepcion("Para el producto punto, los vectores deben tener el mismo tamaño");
		}
		double suma = 0;
		for(int i=0; i<datos.length; i++) {
			suma += this.datos[i] * v.datos[i];
		}
		return suma;
	}
	
	public String toString() {
		int decimales = Configuracion.obtenerInstancia().getDecimales();
		String formato = "%."+decimales+"f";
		String texto = "[ ";
		for(int i=0; i<datos.length; i++) {
			texto += String.format(Locale.US, formato, datos[i]) + " ";
		}
		texto += "]";
		return texto;
	}
	
	public Vector clone() {
		try {
			Vector copia = (Vector) super.clone();
			copia.datos = this.datos.clone();
			return copia;
		}catch (CloneNotSupportedException e) {
			throw new AssertionError("Vector implementa cloneable", e);
		}
	}
	
	@Override
	public boolean equals(Object o) {
		if(this == o) {
			return true;
		}
		if(o == null || getClass() != o.getClass()) {
			return false;
		}
		Vector otro = (Vector) o;
		if(datos.length != otro.datos.length) {
			return false;
		}
		double tolerancia = Configuracion.obtenerInstancia().getTolerancia();
		for(int i=0; i<datos.length; i++) {
			if(Math.abs(datos[i] - otro.datos[i]) > tolerancia) {
				return false;
			}
		}
		return true;
	}
}
