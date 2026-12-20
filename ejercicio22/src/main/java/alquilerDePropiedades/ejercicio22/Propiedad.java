package alquilerDePropiedades.ejercicio22;

import java.util.ArrayList;
import java.util.List;

public class Propiedad {
	private String direccion;
	private String nombre;
	private double precio;
	private List<Reserva> reservas;
	private IPolitica politica;
	public Propiedad(String direccion, String nombre, double precio, IPolitica politica) {
		this.direccion = direccion;
		this.nombre = nombre;
		this.precio = precio;
		this.politica = politica;
		this.reservas = new ArrayList<Reserva>();
	}
	
	public boolean disponible(DateLapse tiempo) {
		return reservas.stream()
				.map(r -> r.getLapso())
				.filter(r -> r.seSuperpone(tiempo))
				.findFirst().isEmpty();
	}
	public void agregarReserva(Reserva r) {
		reservas.add(r);
	}
	public double getPrecio() {
		return precio;
	}
	public double cancelarReserva(Reserva r) {
		reservas.remove(r);
		return politica.calcularMonto(r);
	}
	public double calcularIngresos(DateLapse tiempo) {
		return reservas.stream()
				.filter(r -> r.dentroDeLapso(tiempo))
				.mapToDouble(r -> r.getPrecio())
				.sum() * 0.75;
	}
	public void setPolitica(IPolitica politica) {
		this.politica = politica;
	}
}
