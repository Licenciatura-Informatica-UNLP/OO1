package parciales_2026_1raFechaEJ2;

public class Paquete {
	private double peso;
	private double volumen;
	private double distancia;
	private TipoEnvio te;
	
	public Paquete(double peso, double volumen, double distancia, TipoEnvio te) {
		this.peso = peso;
		this.volumen = volumen;
		this.distancia = distancia;
		this.te = te;
	}
	
	public double calcularCosto() {
		return te.calcularCosto(this);
	}
	
	public double getPeso() {
		return this.peso;
	}
	public double getVolumen() {
		return this.volumen;
	}
	public double getDistancia() {
		return this.distancia;
	}
}
