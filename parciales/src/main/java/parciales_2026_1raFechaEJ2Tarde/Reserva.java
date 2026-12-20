package parciales_2026_1raFechaEJ2Tarde;

import java.time.LocalDate;

public class Reserva {
	private LocalDate fechaReserva;
	private LocalDate fechaActividad;
	private double montoPago;
	private Politica p;
	
	public Reserva(LocalDate fechaReserva, LocalDate fechaActividad, double montoPago, Politica p) {
		super();
		this.fechaReserva = fechaReserva;
		this.fechaActividad = fechaActividad;
		this.montoPago = montoPago;
		this.p = p;
	}
	
	public double calcularReintegro(LocalDate f) {
		return p.calcularReintegro(this, f);
	}

	public LocalDate getFechaReserva() {
		return fechaReserva;
	}

	public void setFechaReserva(LocalDate fechaReserva) {
		this.fechaReserva = fechaReserva;
	}

	public LocalDate getFechaActividad() {
		return fechaActividad;
	}

	public void setFechaActividad(LocalDate fechaActividad) {
		this.fechaActividad = fechaActividad;
	}

	public double getMontoPago() {
		return montoPago;
	}

	public void setMontoPago(double montoPago) {
		this.montoPago = montoPago;
	}

	public Politica getP() {
		return p;
	}

	public void setP(Politica p) {
		this.p = p;
	}
	
}
