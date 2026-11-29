package configuracion;

public class Configuracion {
	//Atributos
	private static Configuracion instancia;
	private double tolerancia;
	private boolean guardarPasos;
	private int decimales;
	public static final double TOLERANCIA_INICIAL = 0;
	
	private Configuracion() {
		
	}
	
	public static Configuracion obtenerInstancia() {
		return instancia;
	}

	public Configuracion getInstancia() {
		return instancia;
	}

	public void setInstancia(Configuracion instancia) {
		this.instancia = instancia;
	}

	public double getTolerancia() {
		return tolerancia;
	}

	public void setTolerancia(double tolerancia) {
		this.tolerancia = tolerancia;
	}

	public boolean getGuardarPasos() {
		return guardarPasos;
	}

	public void setGuardarPasos(boolean guardarPasos) {
		this.guardarPasos = guardarPasos;
	}

	public int getDecimales() {
		return decimales;
	}

	public void setDecimales(int decimales) {
		this.decimales = decimales;
	}
	
	
}
