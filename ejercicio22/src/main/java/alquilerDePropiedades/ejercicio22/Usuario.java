package alquilerDePropiedades.ejercicio22;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
	private String nombre;
	private String direccion;
	private int dni;
	private List<Propiedad> propiedades;
	private List<Reserva> reservas;
	
	public Usuario(String nombre, String direccion, int dni) {
		this.dni = dni;
		this.nombre = nombre;
		this.direccion = direccion;
		propiedades = new ArrayList<Propiedad>();
		reservas = new ArrayList<Reserva>();
	}
	
	public void agregarPropiedad(Propiedad p) {
		propiedades.add(p);
	}
	
	public boolean crearReserva(Propiedad p, DateLapse tiempo) {
		if(p.disponible(tiempo)) {
			Reserva r = new Reserva(tiempo,p);
			reservas.add(r);
			p.agregarReserva(r);
			return true;
		}
		return false;
	}
	public boolean consultarDisponibilidad(DateLapse tiempo, Propiedad p) {
		return p.disponible(tiempo);
	}
	/*public boolean cancelarReserva(Reserva r) {
		if(r.cancelarReserva()) {
			reservas.remove(r);
			return true;
		}
		return false;
	}*/
	public double cancelarReserva(Reserva r) {
		double monto = r.cancelarReserva();
		if(monto != -1)
			reservas.remove(r);
		return monto;
	}
	
	public double calcularIngresos(DateLapse tiempo) {
		return propiedades.stream()
				.mapToDouble(p -> p.calcularIngresos(tiempo))
				.sum();
	}
}
