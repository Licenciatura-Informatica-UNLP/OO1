package serviciosTuristicos.Ejercicio35;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Servicio {
	protected LocalDate fechaIni;
	protected LocalDate fechaFin;
	
	public double calcularCosto() {
		long dias = ChronoUnit.DAYS.between(fechaIni, fechaFin);
		return this.calcularCosto(dias);
	}
	
	public abstract double calcularCosto(long dias);
}
