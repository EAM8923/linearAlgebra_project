package nucleo;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import configuracion.Configuracion;
import excepciones.*;

//Matriz de números reales de mxn

public class Matriz implements Cloneable{
	//Atributos
	private int filas;
	private int columnas;
	private double datos[][];
	private List<Paso> pasos = new ArrayList<>();
	
	//Constructor
	//Se crea una matriz de filasxcolumnas
	public Matriz(int filas, int columnas) {
		if(filas <= 0 || columnas <= 0) {
			throw new IllegalArgumentException("Las dimensiones deben ser positivas");
		}
		this.filas = filas;
		this.columnas = columnas;
		this.datos = new double[filas][columnas];
	}
	
	//Se crea una matriz a partir del arreglo double[][] datos
	public Matriz(double[][] datos) {
		if(datos == null || datos.length == 0 || datos[0] == null || datos[0].length == 0) {
			throw new IllegalArgumentException("El arreglo no puede estar vacio o ser nulo");
		}
		int columnas = datos[0].length;
		//Hay que validar que se tenga misma longitud de filas que de columnas
		for(double[] fila: datos) {
			if(fila == null || fila.length != columnas) {
				throw new IllegalArgumentException("Todas las filas deben tener la misma longitud");
			}
		}
		this.filas = datos.length;
		this.columnas = columnas;
		//se guarda una copia
		this.datos = copiar(datos);
	}
	
	//Método auxiliar copiar. Copia de la matriz completa
	private static double[][] copiar(double[][] origen) {
	    int numFilas = origen.length;
	    int numColumnas = origen[0].length;
	    double[][] copia = new double[numFilas][numColumnas];

	    for (int i = 0; i < numFilas; i++) {
	        for (int j = 0; j < numColumnas; j++) {
	            copia[i][j] = origen[i][j];
	        }
	    }
	    return copia;
	}
	
	//Verificar que i, j sean posiciones validas de la matriz
	private void validarIndices(int i, int j) {
		if(i<0 || i>=filas || j<0 || j>=columnas) {
			throw new IndexOutOfBoundsException("Posición ["+i+","+j+"] fuera de la matriz");
		}
	}

	//getters y setters
	public int getFilas() {
		return filas;
	}

	public int getColumnas() {
		return columnas;
	}

	public double[][] getDatos() {
		return copiar(datos);
	}
	
	//Devuelve el elemento en fila i, columna j
	public double get(int i, int j) {
		validarIndices(i, j);
		return datos[i][j];
	}
	
	//Asignar un valor en la fila i, columna j
	public void set(int i, int j, double valor) {
		validarIndices(i, j);
		datos[i][j] = valor;
	}
	
	public boolean esCuadrada() {
		return filas == columnas;
	}
	
	public List<Paso> getPasos() {
		return pasos;
	}
	
	//Métodos de las operaciones básicas de una matriz
	
	public Matriz sumar(Matriz m) {
		if(filas != m.filas || columnas != m.columnas) {
			throw new DimensionesIncompatiblesExcepcion("Las dimensiones no son iguales");
		}
		Matriz resultado = new Matriz(filas, columnas);
		for(int i=0; i<filas; i++) {
			for(int j=0; j<columnas; j++) {
				resultado.datos[i][j] = this.datos[i][j] + m.datos[i][j];
			}
		}
		return resultado;
	}
	
	public Matriz restar(Matriz m) {
		if(filas != m.filas || columnas != m.columnas) {
			throw new DimensionesIncompatiblesExcepcion("Las dimensiones no son iguales");
		}
		Matriz resultado = new Matriz(filas, columnas);
		for(int i=0; i<filas; i++) {
			for(int j=0; j<columnas; j++) {
				resultado.datos[i][j] = this.datos[i][j] - m.datos[i][j];
			}
		}
		return resultado;
	}
	
	//Requiere que las columnas sean iguales a las filas
	public Matriz multiplicar(Matriz m) {
		if(columnas != m.filas) {
			throw new DimensionesIncompatiblesExcepcion("Para multiplicar las columnas de la primera deben ser iguales a las filas de la segunda");
		}
		Matriz resultado = new Matriz(filas, m.columnas);
		for(int i=0; i<filas; i++) {
			for(int j=0; j<m.columnas; j++) {
				double suma = 0;
				for(int k=0; k<columnas; k++) {
					suma += this.datos[i][k] * m.datos[k][j];
				}
				resultado.datos[i][j] = suma;
			}
		}
		return resultado;
	}

	//Requiere que las columnas sean iguales al tamaño del vector
	public Vector multiplicar(Vector v) {
		if(columnas != v.tam()) {
			throw new DimensionesIncompatiblesExcepcion("Las columnas de la matriz deben coincidir con el tamaño del vector");
		}
		double[] resultado = new double[filas];
		for(int i=0; i<filas; i++) {
			double suma = 0;
			for(int j=0; j<columnas; j++) {
				suma += this.datos[i][j] * v.get(j);
			}
			resultado[i] = suma;
		}
		return new Vector(resultado);
	}

	//Multiplicar cada elemento de la matriz por una escalar
	public Matriz multiplicar(double k) {
		Matriz resultado = new Matriz(filas, columnas);
		for(int i=0; i<filas; i++) {
			for(int j=0; j<columnas; j++) {
				resultado.datos[i][j] = this.datos[i][j] * k;
			}
		}
		return resultado;
	}
	
	//Las filas pasan a las columnas, es un intercambio de dimensiones también
	public Matriz transponer() {
		Matriz resultado = new Matriz(columnas, filas);
		for(int i=0; i<filas; i++) {
			for(int j=0; j<columnas; j++) {
				resultado.datos[j][i] = this.datos[i][j];
			}
		}
		return resultado;
	}
	
	//Suma de la diagonal principal de una matriz cuadrada
	public double traza() {
		if(!esCuadrada()) {
			throw new DimensionesIncompatiblesExcepcion("No se puede hacer si no es una matriz cuadrada");
		}
		double suma=0;
		for(int i=0; i<filas; i++) {
			suma += datos[i][i];
		}
		return suma;
	}
	
	//Matriz identidad de nxn (1 en la diagonal y 0 en el resto de la matriz)
	public static Matriz identidad(int n) {
		if(n<=0) {
			throw new IllegalArgumentException("n debe ser positivo");
		}
		Matriz identidad = new Matriz(n,n);
		for(int i=0; i<n; i++) {
			identidad.datos[i][i] = 1.0;
		}
		return identidad;
	}
	
	//Auxiliares privados

	//Devuelve la fila con el mayor valor absoluto en la columna, buscando desde la fila "desde"
	private static int buscarPivote(double[][] a, int columna, int desde) {
		int mejor = desde;
		for(int i=desde+1; i<a.length; i++) {
			if(Math.abs(a[i][columna]) > Math.abs(a[mejor][columna])) {
				mejor = i;
			}
		}
		return mejor;
	}

	private static void intercambiarFilas(double[][] a, int i, int j) {
		double[] temporal = a[i];
		a[i] = a[j];
		a[j] = temporal;
	}

	//Si Configuracion tiene activado guardarPasos, agrega un Paso con la operación y cómo quedó la matriz
	private void registrarPaso(String descripcion, double[][] a) {
		if(Configuracion.obtenerInstancia().getGuardarPasos()) {
			pasos.add(new Paso(descripcion, new Matriz(a).toString()));
		}
	}

	private static String numero(double valor) {
	    int decimales = Configuracion.obtenerInstancia().getDecimales();
	    if (Math.abs(valor) < 1e-12) {
	        valor = 0.0;
	    }
	    String formato = "%." + decimales + "f";
	    return String.format(Locale.US, formato, valor);
	}

	//Forma escalonada reducida (Gauss-Jordan) con pivoteo parcial; guarda los pasos
	public Matriz escalonadaReducida() {
		pasos.clear();
		double tol = Configuracion.obtenerInstancia().getTolerancia();
		double[][] a = copiar(datos);
		registrarPaso("Matriz inicial", a);

		int fila = 0;
		for(int c=0; c<columnas && fila<filas; c++) {
			int p = buscarPivote(a, c, fila);
			if(Math.abs(a[p][c]) < tol) {
				continue; //no hay pivote en esta columna
			}
			if(p != fila) {
				intercambiarFilas(a, fila, p);
				registrarPaso("F" + (fila+1) + " <-> F" + (p+1), a);
			}
			double pivote = a[fila][c];
			for(int j=0; j<columnas; j++) {
				a[fila][j] /= pivote;
			}
			registrarPaso("F" + (fila+1) + " <- F" + (fila+1) + " / " + numero(pivote), a);

			for(int i=0; i<filas; i++) {
				if(i == fila) {
					continue;
				}
				double factor = a[i][c];
				if(Math.abs(factor) < tol) {
					continue;
				}
				for(int j=0; j<columnas; j++) {
					a[i][j] -= factor * a[fila][j];
				}
				registrarPaso("F" + (i+1) + " <- F" + (i+1) + " - (" + numero(factor) + ") * F" + (fila+1), a);
			}
			fila++;
		}
		return new Matriz(a);
	}

	//Determinante por eliminación hacia adelante, el signo cambia con cada intercambio de filas
	public double determinante() {
		if(!esCuadrada()) {
			throw new DimensionesIncompatiblesExcepcion("El determinante requiere una matriz cuadrada");
		}
		double tol = Configuracion.obtenerInstancia().getTolerancia();
		double[][] a = copiar(datos);
		double det = 1.0;

		for(int c=0; c<filas; c++) {
			int p = buscarPivote(a, c, c);
			if(Math.abs(a[p][c]) < tol) {
				return 0.0;
			}
			if(p != c) {
				intercambiarFilas(a, c, p);
				det = -det;
			}
			det *= a[c][c];
			for(int i=c+1; i<filas; i++) {
				double factor = a[i][c] / a[c][c];
				for(int j=c; j<filas; j++) {			
					a[i][j] -= factor * a[c][j];
				}
			}
		}
		return det;
	}

	//Inversa por Gauss-Jordan sobre [A | I]; guarda los pasos
	public Matriz inversa() {
		if(!esCuadrada()) {
			throw new DimensionesIncompatiblesExcepcion("La inversa requiere una matriz cuadrada");
		}
		pasos.clear();
		double tol = Configuracion.obtenerInstancia().getTolerancia();
		int n = filas;

		double[][] a = new double[n][2*n];
		for(int i=0; i<n; i++) {
			for(int j=0; j<n; j++) {
				a[i][j] = datos[i][j];
			}
			a[i][n+i] = 1.0;
		}
		registrarPaso("Matriz inicial [A | I]", a);

		for(int c=0; c<n; c++) {
			int p = buscarPivote(a, c, c);
			if(Math.abs(a[p][c]) < tol) {
				throw new MatrizSingularException("La matriz es singular, no tiene inversa");
			}
			if(p != c) {
				intercambiarFilas(a, c, p);
				registrarPaso("F" + (c+1) + " <-> F" + (p+1), a);
			}
			double pivote = a[c][c];
			for(int j=0; j<2*n; j++) {
				a[c][j] /= pivote;
			}
			registrarPaso("F" + (c+1) + " <- F" + (c+1) + " / " + numero(pivote), a);

			for(int i=0; i<n; i++) {
				if(i == c) {
					continue;
				}
				double factor = a[i][c];
				if(Math.abs(factor) < tol) {
					continue;
				}
				for(int j=0; j<2*n; j++) {
					a[i][j] -= factor * a[c][j];
				}
				registrarPaso("F" + (i+1) + " <- F" + (i+1) + " - (" + numero(factor) + ") * F" + (c+1), a);
			}
		}

		Matriz resultado = new Matriz(n, n);
		for(int i=0; i<n; i++) {
			for(int j=0; j<n; j++) {
				resultado.datos[i][j] = a[i][n+j];
			}
		}
		return resultado;
	}
	
	//Una fila por línea con la cantidad de decimales de la configuración 
	public String toString() {
		int decimales = Configuracion.obtenerInstancia().getDecimales();
		String formato = "%." + decimales + "f";
		String texto = "";
		
		for(int i=0; i<filas; i++) {
			if(i>0) {
				texto += "\n";
			}
			texto += "[";
			for(int j=0; j<columnas; j++){//Locale.US fuerza el punto decimal sin importar el idioma
				texto += String.format(Locale.US, formato, datos[i][j]) + " ";
			}
			texto += "]";
		}
		return texto;
	}
	
	//copia profunda de la matriz
	public Matriz clone() {
		try {
			Matriz copia = (Matriz) super.clone();
			copia.datos = copiar(this.datos);
			copia.pasos = new ArrayList<>(this.pasos);
			return copia;
		}catch(CloneNotSupportedException e) {
			throw new AssertionError("Matriz implementa cloneable", e);
		}
	}
	
	//Dos matrices son iguales si tienen las mismas dimensiones y valores casi iguales  
	public boolean equals(Object o) {
		if(this == o) {//es el mismo objeto
			return true;
		}
		
		if(o == null || getClass() != o.getClass()) {//distingue Matriz de una MatrizDiagonal
			return false;
		}
		
		Matriz otra = (Matriz) o;
		if(filas != otra.filas || columnas != otra.columnas) {
			return false;
		}
		double tolerancia = Configuracion.obtenerInstancia().getTolerancia();
		for(int i=0; i<filas; i++) {
			for(int j=0; j<columnas; j++) {
				if((Math.abs(datos[i][j] - otra.datos[i][j]) > tolerancia)) {
					return false;
				}
			}
		}
		return true;
		
	}
}
