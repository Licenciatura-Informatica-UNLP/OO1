package parciales_2025_2daFecha;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Solicitud {
	private List<TipoTrabajo> trabajos;
	private LocalDate fecha;
	private LocalDateTime hora; // de que tipo deberia de ser la hora?
	private boolean confirmado;
	private int dni;
	
	public Solicitud(int dni, TipoTrabajo t) {
		this.trabajos = new ArrayList<TipoTrabajo>();
		this.trabajos.add(t);
		this.fecha = LocalDate.now();
		this.hora = LocalDateTime.now();
		this.dni = dni;
		this.confirmado = false;
	}
	
	public void agregarTrabajo(TipoTrabajo t) {
		this.trabajos.add(t);
	}
	
	public double calcularDuracion() {
		return this.trabajos.stream()
							.mapToDouble(t -> t.calcularDuracion())
							.sum();
	}
	
	public double calcularCosto() {
		return this.trabajos.stream()
							.mapToDouble(t -> t.calcularCosto())
							.sum();
	}
	
	public void confirmarSolicitud() {
		if (!this.confirmado) {
			
		}
	}
}
