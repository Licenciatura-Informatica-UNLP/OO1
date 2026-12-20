package empresaEnvios.ejercicio30;

import java.time.LocalDate;

public abstract class Envio {
	public LocalDate fecha;
	private String origen;
	private String destino;
	protected double peso;
	
	public Envio(LocalDate fecha, double peso) {
		this.fecha = fecha;
		this.peso = peso;
	}
	
	public boolean estaEnPeriodo(LocalDate ini, LocalDate fin) {
		return !fecha.isBefore(ini) && !fecha.isAfter(fin);
	}
	public abstract double calcularMonto();
}
