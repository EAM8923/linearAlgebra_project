package nucleo;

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
		return descripcion;
		
	}
	
	public boolean equals(Object o) {
		return false;
	}
	
}
