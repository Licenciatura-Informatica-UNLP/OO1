package parciales_2025_ej2_29_11;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Usuario {
	private String nombre;
	private String email;
	private List<Suscripcion> suscripciones;
	
	public Usuario(String nombre, String email) {
		this.nombre = nombre;
		this.email = email;
		this.suscripciones = new ArrayList<Suscripcion>();
	}
	
	public double montoAPagar(LocalDate d) {
		return suscripciones.stream()
				.mapToDouble(s -> s.montoAPagar(d))
				.sum();
	}
	
	public void addSuscripcion(Suscripcion s) {
		this.suscripciones.add(s);
	}
	
	public void eliminarSuscripcion(Suscripcion s) {
		this.suscripciones.remove(s);
	}
}
