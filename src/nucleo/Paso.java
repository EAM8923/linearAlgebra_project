package nucleo;

import java.util.Objects;

public class Paso {
	//Atributos
	private final String descripcion;
	private final String matriz;
	
	public Paso(String descripcion, String matriz) {
		this.descripcion = descripcion;
		this.matriz = matriz;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public String getMatriz() {
		return matriz;
	}
	
	public String toString() {
		return descripcion + "\n" + matriz;
	}
	
	public boolean equals(Object o) {
		if(this == o) {
			return true;
		}
		if(o == null || getClass() != o.getClass()) {
			return false;
		}
		Paso otro = (Paso) o;
		return Objects.equals(descripcion, otro.descripcion) && Objects.equals(matriz, otro.matriz);
	}
	
}
