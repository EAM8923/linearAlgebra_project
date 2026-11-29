package nucleo;

import java.util.List;

public class Matriz implements Cloneable{
	//Atributos
	private int filas;
	private int columnas;
	private double datos[][];
	private List<Paso> pasos;
	
	public Matriz(int filas, int columnas) {
		
	}
	
	public Matriz(double[][] datos) {
		
	}

	public int getFilas() {
		return filas;
	}

	public int getColumnas() {
		return columnas;
	}

	public double[][] getDatos() {
		return datos;
	}

	public List<Paso> getPasos() {
		return pasos;
	}
	
	public double get(int i, int j) {
		return j; 
	}
	public void set(int i, int j, double valor) {
		
	}

	public Matriz sumar(Matriz m) {
		return m;
		
	}
	
	public Matriz restar(Matriz m) {
		return m;
	}
	
	public Matriz multiplicar(Matriz m) {
		return m;
	}

	public Vector multiplicar(Vector v) {
		return v;
	}

	public Matriz multiplicar(double k) {
		return null;
	}
	
	public Matriz transponer() {
		return null;
	}
	
	public double traza() {
		return 0.0;
	}
	
	public Matriz escalonadaReducida() {
		return null;
	}
	
	public double determinante() {
		return 0.0;
	}
	
	public Matriz inversa() {
		return null;
	}
	
	public static Matriz identidad(int n) {
		return null;
	}
	
	public String toString() {
		return null;
	}
	
	public Matriz clone() {
		return null;
	}
	
	public boolean equals(Object o) {
		return false;
	}
}
