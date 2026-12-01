package archivos;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import excepciones.DimensionesIncompatiblesExcepcion;
import nucleo.Matriz;

public class ArchivoMatriz {

	//Escribe una fila por linea, con los valores separados por comas
	public static void guardar(Matriz m, String ruta) throws IOException {
		try(PrintWriter salida = new PrintWriter(ruta)) {
			for(int i=0; i<m.getFilas(); i++) {
				for(int j=0; j<m.getColumnas(); j++) {
					if(j > 0) {
						salida.print(",");
					}
					salida.print(m.get(i, j));
				}
				salida.println();
			}
		}
	}

	//Lee un CSV y construye la matriz, todas las filas deben tener la misma cantidad de valores
	public static Matriz cargar(String ruta) throws IOException {
		List<double[]> filas = new ArrayList<>();

		try(Scanner entrada = new Scanner(new File(ruta))) {
			while(entrada.hasNextLine()) {
				String linea = entrada.nextLine().trim();
				if(linea.isEmpty()) {
					continue; //se ignoran las líneas vacías
				}
				String[] partes = linea.split(",");
				double[] fila = new double[partes.length];
				for(int j=0; j<partes.length; j++) {
					try {
						fila[j] = Double.parseDouble(partes[j].trim());
					}catch(NumberFormatException e) {
						throw new IOException("Valor no numérico: '" + partes[j].trim() + "'");
					}
				}
				if(!filas.isEmpty() && fila.length != filas.get(0).length) {
					throw new DimensionesIncompatiblesExcepcion("Todas las filas deben tener la misma cantidad de valores");
				}
				filas.add(fila);
			}
		}

		if(filas.isEmpty()) {
			throw new IOException("El archivo está vacío");
		}
		return new Matriz(filas.toArray(new double[0][]));
	}
}