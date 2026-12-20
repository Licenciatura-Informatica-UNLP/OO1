package parciales_2026_1raFechaEJ2Tarde;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Flexible implements Politica{
	private double cargo;
	
	public Flexible(double cargo) {
		this.cargo = cargo;
	}
	
	public double calcularReintegro(Reserva r, LocalDate f) {
		long diasDesdeReserva = ChronoUnit.DAYS.between(r.getFechaReserva(), f);
		long diasRestantes = ChronoUnit.DAYS.between(f, r.getFechaActividad());
		if(diasRestantes <= 0) return 0;
		if(diasDesdeReserva <= 2 ) {
			return r.getMontoPago() + this.cargo;
		}
		return r.getMontoPago() * 0.6;
	}
}
