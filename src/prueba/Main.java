package prueba;

import configuracion.Configuracion;
import excepciones.DimensionesIncompatiblesExcepcion;
import nucleo.Matriz;
import nucleo.Paso;
import nucleo.Vector;
import sistema.Solucion;
import sistema.SistemaLineal;
import sistema.TipoSolucion;

public class Main {

	public static void main(String[] args) {
		Configuracion.obtenerInstancia(); // asegura que el singleton exista

		// 1. Solución única (3x3) -> esperado x = [2, 3, -1]
		titulo("1. Solución única");
		Matriz a1 = new Matriz(new double[][] { { 2, 1, -1 }, { -3, -1, 2 }, { -2, 1, 2 } });
		Vector b1 = new Vector(new double[] { 8, -11, -3 });
		SistemaLineal s1 = new SistemaLineal(a1, b1);
		System.out.println(s1);
		Solucion sol1 = s1.resolver();
		System.out.println(sol1);
		verificar("tipo UNICA", sol1.getTipo() == TipoSolucion.UNICA);
		verificar("x = [2, 3, -1]", sol1.getValores().equals(new Vector(new double[] { 2, 3, -1 })));
		verificar("A * x == b", a1.multiplicar(sol1.getValores()).equals(b1));

		// 2. Pasos del procedimiento
		titulo("2. Paso a paso");
		verificar("hay pasos guardados", !sol1.getPasos().isEmpty());
		int n = 1;
		for (Paso p : sol1.getPasos()) {
			System.out.println("Paso " + n++ + ": " + p);
		}

		// 3. Infinitas soluciones -> esperado particular [0, 3, 0]
		titulo("3. Infinitas soluciones");
		Matriz a2 = new Matriz(new double[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } });
		Vector b2 = new Vector(new double[] { 6, 15, 24 });
		Solucion sol2 = new SistemaLineal(a2, b2).resolver();
		System.out.println(sol2);
		verificar("tipo INFINITA", sol2.getTipo() == TipoSolucion.INFINITA);
		verificar("la solución particular cumple A * x == b", a2.multiplicar(sol2.getValores()).equals(b2));

		// 4. Sin solución
		titulo("4. Sin solución");
		Matriz a3 = new Matriz(new double[][] { { 1, 1 }, { 2, 2 } });
		Vector b3 = new Vector(new double[] { 2, 5 });
		Solucion sol3 = new SistemaLineal(a3, b3).resolver();
		System.out.println(sol3);
		verificar("tipo NINGUNA", sol3.getTipo() == TipoSolucion.SIN_SOLUCION);
		verificar("valores es null", sol3.getValores() == null);

		// 5. Sistema rectangular (3 ecuaciones, 2 incógnitas, consistente) -> [1, 2]
		titulo("5. Rectangular (3x2)");
		Matriz a4 = new Matriz(new double[][] { { 1, 0 }, { 0, 1 }, { 1, 1 } });
		Vector b4 = new Vector(new double[] { 1, 2, 3 });
		Solucion sol4 = new SistemaLineal(a4, b4).resolver();
		System.out.println(sol4);
		verificar("tipo UNICA", sol4.getTipo() == TipoSolucion.UNICA);
		verificar("x = [1, 2]", sol4.getValores().equals(new Vector(new double[] { 1, 2 })));

		// 6. Validación de dimensiones
		titulo("6. Dimensiones incompatibles");
		try {
			new SistemaLineal(a3, b1); // matriz de 2 filas, vector de 3 valores
			verificar("debía lanzar excepción", false);
		} catch (DimensionesIncompatiblesExcepcion e) {
			System.out.println("Excepción capturada: " + e.getMessage());
			verificar("se lanzó DimensionesIncompatiblesExcepcion", true);
		}

		// 7. equals y copias defensivas
		titulo("7. equals y copias defensivas");
		SistemaLineal copia = new SistemaLineal(a1, b1);
		verificar("dos sistemas con los mismos datos son equals", s1.equals(copia));
		verificar("equals implica el mismo hashCode", s1.hashCode() == copia.hashCode());
		verificar("soluciones iguales son equals", sol1.equals(copia.resolver()));
		verificar("soluciones distintas no son equals", !sol1.equals(sol2));

		a1.set(0, 0, 999); // modificar la matriz original NO debe afectar al sistema
		verificar("el sistema no cambia si se modifica la matriz original", s1.equals(copia));

		s1.getCoeficientes().set(0, 0, 999); // modificar la copia devuelta NO debe afectar al sistema
		verificar("getCoeficientes devuelve una copia", s1.equals(copia));

		sol1.getValores().set(0, 999);
		verificar("getValores devuelve una copia", sol1.getValores().get(0) == 2);

		sol1.getPasos().clear();
		verificar("getPasos devuelve una copia", !sol1.getPasos().isEmpty());

		/*
		 * 8. Apagar el registro de pasos (opcional).
		 * Cambia el nombre del setter por el que tengas en Configuracion.
		 *
		 * Configuracion.obtenerInstancia().setGuardarPasos(false);
		 * Solucion sinPasos = new SistemaLineal(new Matriz(new double[][] { { 1, 1 }, { 1, -1 } }),
		 *         new Vector(new double[] { 3, 1 })).resolver();
		 * verificar("sin pasos cuando guardarPasos = false", sinPasos.getPasos().isEmpty());
		 * Configuracion.obtenerInstancia().setGuardarPasos(true);
		 */

		System.out.println("\nPruebas terminadas.");
	}

	private static void titulo(String texto) {
		System.out.println("\n=== " + texto + " ===");
	}

	private static void verificar(String descripcion, boolean condicion) {
		System.out.println((condicion ? "[OK]    " : "[FALLA] ") + descripcion);
	}
}