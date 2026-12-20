package parciales_2025_ej2_29_11;

import java.time.LocalDate;

public class PackPromo extends Suscripcion{
	private int cantDias;
	private double precioPorDia;
	
	public PackPromo(int cantDias, double precioPorDia,LocalDate f) {
		super(f);
		this.cantDias = cantDias;
		this.precioPorDia = precioPorDia;
	}
	
	public double calcularPrecioBase() {
		return this.precioPorDia * this.cantDias;
	}
}
