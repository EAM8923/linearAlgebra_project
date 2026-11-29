package especiales;

import nucleo.Matriz;

public class MatrizDiagonal extends Matriz{

	public MatrizDiagonal(double[] diagonal) {
		super(diagonal.length, diagonal.length);
		for (int i = 0; i < diagonal.length; i++) {
			super.set(i, i, diagonal[i]);
		}
	}
	
	public void set(int i, int j, double valor) {
		
	}
	
	public double determinante() {
		return 0;
	}

	public Matriz inversa() {
		return null;
	}

	public String toString() {
		return null;
	}

	public MatrizDiagonal clone() {
		return null;
	}

	public boolean equals(Object o) {
		return false;
	}

}
