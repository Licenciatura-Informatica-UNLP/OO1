package parciales_2025_2daFecha;

public class Impresion3D implements TipoTrabajo{
	private int Grfilamento;
	private String nombre;
	
	public double calcularCosto() {
		return 5 * this.Grfilamento + 2 * this.calcularDuracion();
	}
	
	public double calcularDuracion() {
		return (this.Grfilamento * 1) / 100;
	}
}
