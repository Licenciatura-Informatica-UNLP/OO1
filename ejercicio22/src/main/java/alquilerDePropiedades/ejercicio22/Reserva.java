package alquilerDePropiedades.ejercicio22;

import java.time.LocalDate;

public class Reserva {
	private DateLapse tiempo;
	private Propiedad propiedad;
	private double precio; // asumo que el precio de un alquiler puede cambiar
	
	public Reserva(DateLapse tiempo, Propiedad propiedad) {
		this.tiempo = tiempo;
		this.propiedad = propiedad;
		precio = calcularPrecio();
	}
	public double calcularPrecio() {
		return tiempo.sizeInDays() * propiedad.getPrecio();
	}
	
	public double getPrecio() {
		return precio;
	}
	public DateLapse getLapso() {
		return tiempo;
	}
	/*public boolean cancelarReserva() {
		if(!tiempo.includesDate(LocalDate.now())) {
			propiedad.cancelarReserva(this);
			return true;
		}
		return false;
	}*/
	public double cancelarReserva() {
		if(!tiempo.includesDate(LocalDate.now())) {
			return propiedad.cancelarReserva(this);
		}
		return -1;
	}
	public boolean dentroDeLapso(DateLapse otro) {
		return otro.includesDate(tiempo.getFrom()) && otro.includesDate(tiempo.getTo());
	}
}
