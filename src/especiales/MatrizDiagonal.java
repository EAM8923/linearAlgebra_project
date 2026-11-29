package especiales;

import configuracion.Configuracion;
import excepciones.MatrizSingularException;
import nucleo.Matriz;

//Hereda de Matriz las operaciones básicas y sobreescribe determinante e inversa
public class MatrizDiagonal extends Matriz{

	public MatrizDiagonal(double[] diagonal) {
		super(diagonal.length, diagonal.length);
		for (int i = 0; i < diagonal.length; i++) {
			super.set(i, i, diagonal[i]);
		}
	}
	
	//Fuera de la diagonal solo se aceptan 0, cualquier otro valor hace que no sea diagonal
	public void set(int i, int j, double valor) {
		if(i != j && valor != 0) {
			throw new IllegalArgumentException("No cumple con ser una matriz diagonal, debe tener cero en todo menos su diagonal");
		}
		super.set(i,  j,  valor);
	}
	
	//Determinante sobreescrito, su determinante es el producto de la diagonal
	public double determinante() {
		double producto = 1;
		for(int i=0; i<getFilas(); i++) {
			producto *= get(i, i);
		}
		return producto;
	}

	//La inversa de la matriz diagonal es otra diagonal con su inverso
	//Si algún elemento es 0 de la diagonal, no tiene inversa
	public Matriz inversa() {
		double tolerancia = Configuracion.obtenerInstancia().getTolerancia();
		double[] inversos = new double[getFilas()];
		for(int i=0; i<getFilas(); i++) {
			double d = get(i,i);
			//La comparación se hace con la tolerancia por los errores de redondeo en double
			if(Math.abs(d) <= tolerancia) {
				throw new MatrizSingularException("La matriz diagonal no tiene inversa por tener un cero en su diagonal");
			}
			inversos[i] = 1.0 / d;
		}
		return new MatrizDiagonal(inversos);
	}

	public String toString() {
		return "Matriz diagonal " + getFilas() + "X" +getColumnas() +"\n" + super.toString();
	}

	public MatrizDiagonal clone() {
		return (MatrizDiagonal) super.clone();
	}

}
