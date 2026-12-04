//Israel Israel Bailey Ibarra - 762797
// Edgar Osvaldo Ángel Mercado - 763653


package prueba;

import java.io.IOException;
import java.io.PrintWriter;

import archivos.ArchivoMatriz;
import excepciones.DimensionesIncompatiblesExcepcion;
import nucleo.Matriz;
import nucleo.Vector;
import sistema.SistemaLineal;
import sistema.Solucion;
import sistema.TipoSolucion;

public class Main {

	public static void main(String[] args) throws IOException {

		// 1. Guardar y cargar una matriz (ida y vuelta)
		titulo("1. Guardar y cargar");
		Matriz original = new Matriz(new double[][] { { 1.5, 2, 3 }, { 4, 5.25, 6 } });
		ArchivoMatriz.guardar(original, "prueba.csv");
		Matriz leida = ArchivoMatriz.cargar("prueba.csv");
		System.out.println(leida);
		verificar("la matriz cargada es igual a la guardada", original.equals(leida));
		verificar("conserva las dimensiones 2x3", leida.getFilas() == 2 && leida.getColumnas() == 3);

		// 2. Inversa guardada y recuperada
		titulo("2. Inversa guardada en CSV");
		Matriz a = new Matriz(new double[][] { { 2, 1, -1 }, { -3, -1, 2 }, { -2, 1, 2 } });
		Matriz inversa = a.inversa();
		ArchivoMatriz.guardar(inversa, "inversa.csv");
		verificar("la inversa se recupera igual", ArchivoMatriz.cargar("inversa.csv").equals(inversa));

		// 3. Integración: cargar [A | b] desde un archivo y resolver
		titulo("3. Resolver un sistema desde archivo");
		Matriz aumentadaGuardada = new Matriz(new double[][] {
			{ 2, 1, -1, 8 }, { -3, -1, 2, -11 }, { -2, 1, 2, -3 } });
		ArchivoMatriz.guardar(aumentadaGuardada, "sistema.csv");

		Matriz aumentada = ArchivoMatriz.cargar("sistema.csv");
		int m = aumentada.getFilas();
		int n = aumentada.getColumnas() - 1;
		Matriz coeficientes = new Matriz(m, n);
		double[] terminos = new double[m];
		for (int i = 0; i < m; i++) {
			for (int j = 0; j < n; j++) {
				coeficientes.set(i, j, aumentada.get(i, j));
			}
			terminos[i] = aumentada.get(i, n);
		}
		Solucion sol = new SistemaLineal(coeficientes, new Vector(terminos)).resolver();
		System.out.println(sol);
		verificar("tipo UNICA", sol.getTipo() == TipoSolucion.UNICA);
		verificar("x = [2, 3, -1]", sol.getValores().equals(new Vector(new double[] { 2, 3, -1 })));

		// 4. Errores: filas de distinta longitud
		titulo("4. Archivo con filas desiguales");
		try (PrintWriter pw = new PrintWriter("desigual.csv")) {
			pw.println("1,2,3");
			pw.println("4,5");
		}
		try {
			ArchivoMatriz.cargar("desigual.csv");
			verificar("debía lanzar excepción", false);
		} catch (DimensionesIncompatiblesExcepcion e) {
			System.out.println("Excepción capturada: " + e.getMessage());
			verificar("DimensionesIncompatiblesExcepcion", true);
		}

		// 5. Errores: texto en lugar de números
		titulo("5. Archivo con texto");
		try (PrintWriter pw = new PrintWriter("texto.csv")) {
			pw.println("1,2,hola");
		}
		try {
			ArchivoMatriz.cargar("texto.csv");
			verificar("debía lanzar excepción", false);
		} catch (IOException e) {
			System.out.println("Excepción capturada: " + e.getMessage());
			verificar("IOException por valor no numérico", true);
		}

		// 6. Errores: archivo vacío
		titulo("6. Archivo vacío");
		try (PrintWriter pw = new PrintWriter("vacio.csv")) {
			// no se escribe nada
		}
		try {
			ArchivoMatriz.cargar("vacio.csv");
			verificar("debía lanzar excepción", false);
		} catch (IOException e) {
			System.out.println("Excepción capturada: " + e.getMessage());
			verificar("IOException por archivo vacío", true);
		}

		// 7. Errores: archivo inexistente
		titulo("7. Archivo inexistente");
		try {
			ArchivoMatriz.cargar("no_existe.csv");
			verificar("debía lanzar excepción", false);
		} catch (IOException e) {
			System.out.println("Excepción capturada: " + e.getMessage());
			verificar("IOException por archivo inexistente", true);
		}

		System.out.println("\nPruebas terminadas.");
	}

	private static void titulo(String texto) {
		System.out.println("\n=== " + texto + " ===");
	}

	private static void verificar(String descripcion, boolean condicion) {
		System.out.println((condicion ? "[OK]    " : "[FALLA] ") + descripcion);
	}
}