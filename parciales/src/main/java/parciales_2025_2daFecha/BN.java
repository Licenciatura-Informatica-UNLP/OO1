package parciales_2025_2daFecha;

public class BN implements TipoTrabajo{
	private int cantHojas;
	private Tipo tipo;
	
	public BN(int cantHojas, Tipo tipo) {
		this.cantHojas = cantHojas;
		this.tipo = tipo;
	}
	
	public double calcularCosto() {
		return tipo.calcularCosto(this.cantHojas);
	}
	
	public double calcularDuracion() {
		return 0.1 * this.cantHojas;
	}
}
