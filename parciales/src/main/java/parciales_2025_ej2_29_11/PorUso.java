package parciales_2025_ej2_29_11;

import java.time.LocalDate;

public class PorUso extends Suscripcion {
	private double limiteGB;
	private double precioPorGB;
	
	public PorUso(double limite, double precioPorGB, LocalDate f) {
		super(f);
		this.limiteGB = limite;
		this.precioPorGB = precioPorGB;
	}
	
	public double calcularPrecioBase() {
		return this.limiteGB * this.precioPorGB;
	}
}
