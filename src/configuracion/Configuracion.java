package configuracion;

public class Configuracion {//SINGLETON
	//Atributos
	private static Configuracion instancia;
	private double tolerancia;
	private boolean guardarPasos;
	private int decimales;
	//Constante que define la tolerancia entre dos números si son iguales o no
	public static final double TOLERANCIA_INICIAL = 1e-9;
	
	//Constructor privado
	private Configuracion() {
		this.tolerancia = TOLERANCIA_INICIAL;
		this.guardarPasos = true;
		this.decimales = 4;
	}
	
	//Retorno de la única instancia
	public static Configuracion obtenerInstancia() {
		if(instancia == null) {
			instancia = new Configuracion();
		}
		return instancia;
	}

	//getters y setters
	public Configuracion getInstancia() {
		return instancia;
	}

	public void setInstancia(Configuracion instancia) {
		Configuracion.instancia = instancia;
	}

	public double getTolerancia() {
		return tolerancia;
	}

	public void setTolerancia(double tolerancia) {
		if(tolerancia < 0) {//la tolerancia debe ser positiva
			throw new IllegalArgumentException("La tolerancia debe ser positiva");
		}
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
	
	//Métodos

	//No puede haber decimales negativos
	public void setDecimales(int decimales) {
		if(decimales < 0) {
			throw new IllegalArgumentException("Los decimales no pueden ser negativos");
		}
		this.decimales = decimales;
		
	}
	
	
}
