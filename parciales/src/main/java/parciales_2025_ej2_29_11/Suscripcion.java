package parciales_2025_ej2_29_11;

import java.time.LocalDate;

public abstract class Suscripcion {
	private LocalDate fechaIni;
	
	public Suscripcion(LocalDate f) {
		this.fechaIni = f;
	}
	
	public double montoAPagar(LocalDate f) {
		double monto = this.calcularPrecioBase();
		double recargo = this.calcularRecargo(f, monto);
		return this.calcularIVA(monto + recargo);
	}
	public double calcularRecargo(LocalDate f, double monto) {
		if(f.isAfter(this.fechaIni)) {
			return monto * 0.3;
		}
		return 0;
	}
	public double calcularIVA(double monto) {
		double iva = monto * 0.21;
		return monto + iva;
	}
	public abstract double calcularPrecioBase();
}
