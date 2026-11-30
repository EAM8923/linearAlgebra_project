package prueba;

import configuracion.*;
import excepciones.*;
import nucleo.*;

public class Main {
    public static void main(String[] args) {
        Configuracion cfg = Configuracion.obtenerInstancia();
        cfg.setGuardarPasos(true);
        cfg.setDecimales(2);

        double[][] datosA = {
            {2, 1, -1},
            {-3, -1, 2},
            {-2, 1, 2}
        };

        double[][] datosB = {
            {1, 0, 2},
            {0, 3, -1},
            {4, 1, 1}
        };

        Matriz a = new Matriz(datosA);
        Matriz b = new Matriz(datosB);

        System.out.println("=== A ===");
        System.out.println(a);

        System.out.println("\n=== B ===");
        System.out.println(b);

        System.out.println("\n=== A + B ===");
        System.out.println(a.sumar(b));

        System.out.println("\n=== A * B ===");
        System.out.println(a.multiplicar(b));

        System.out.println("\n=== Traza(A) ===");
        System.out.println(a.traza());

        System.out.println("\n=== Determinante(A) ===");
        System.out.println(a.determinante());

        System.out.println("\n=== Escalonada reducida de A ===");
        Matriz rref = a.escalonadaReducida();
        System.out.println(rref);
        imprimirPasos(a);

        System.out.println("\n=== Inversa de A ===");
        try {
            Matriz inv = a.inversa();
            System.out.println(inv);
            imprimirPasos(a);

            System.out.println("\n=== Verificacion A * A^-1 ===");
            Matriz identidadCalc = a.multiplicar(inv);
            Matriz identidadEsp = Matriz.identidad(a.getFilas());
            System.out.println(identidadCalc);
            System.out.println("¿Coincide con identidad? " + identidadCalc.equals(identidadEsp));
        } catch (MatrizSingularException | DimensionesIncompatiblesExcepcion e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Prueba de clonacion y equals
        Matriz copiaA = a.clone();
        System.out.println("\n=== Clone y equals ===");
        System.out.println("copiaA.equals(a): " + copiaA.equals(a));
        System.out.println("misma referencia: " + (copiaA == a));

        // Prueba de matriz singular
        Matriz singular = new Matriz(new double[][] {
            {1, 2},
            {2, 4}
        });
        System.out.println("\n=== Prueba matriz singular ===");
        System.out.println("Determinante: " + singular.determinante());
        try {
            singular.inversa();
        } catch (MatrizSingularException e) {
            System.out.println("Excepcion esperada en inversa(): " + e.getMessage());
        }
    }

    private static void imprimirPasos(Matriz m) {
        System.out.println("--- Pasos registrados (" + m.getPasos().size() + ") ---");
        for (Paso p : m.getPasos()) {
            System.out.println(p);
        }
    }
}