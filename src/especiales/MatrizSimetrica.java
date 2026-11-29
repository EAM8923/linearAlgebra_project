package especiales;

import configuracion.Configuracion;
import excepciones.DimensionesIncompatiblesExcepcion;
import nucleo.Matriz;

//Es una matriz con a[i][j] == a[j][i] para todo i, j
//Es igual a su transpuesta con respecto a la diagonal

//Hereda de Matriz las operaciones básicas, sobreescribe set() para que la matriz
//nunca deje de ser simétrica después de crearse
public class MatrizSimetrica extends Matriz{

	//Constructor
	//Crea una matriz simétrica a partir de un arreglo bidimensional
	public MatrizSimetrica(double[][] datos) {
		//Se construye como una matriz nomal
		super(datos);
		//se valida que sea cuadrada
		if(!esCuadrada()) {
			throw new DimensionesIncompatiblesExcepcion("Una matriz simétrica debe ser cuadrada");
		}
		//Se revisa solo la parte de arriba de la diagonal (j>i)
		//con cada par (i, j) se compara con su espejo (j, i)
		double tolerancia = Configuracion.obtenerInstancia().getTolerancia();
		for(int i=0; i<getFilas(); i++) {
			for(int j=i+1; j<getColumnas(); j++) {
				if(!(Math.abs(get(i, j) - get(j, i)) <= tolerancia)) {
					throw new IllegalArgumentException("La matriz no es simétrica");
				}
			}
		}
		
	}

	//Al cambiar (i, j) también cambia (j, i) para siga siendo simétrica
	public void set(int i, int j, double valor) {
		//La primera llamada al padre valida los índices y asigna (i, j)
		super.set(i,  j,  valor);
		//La segunda llamada asigna el elemento espejo
		super.set(j,  i, valor);
	}

	public String toString() {
		return "Matriz simétrica " + getFilas() +"X"+ getColumnas() + "\n" + super.toString();
	}

	public MatrizSimetrica clone() {
		return (MatrizSimetrica) super.clone();	
	}
}
