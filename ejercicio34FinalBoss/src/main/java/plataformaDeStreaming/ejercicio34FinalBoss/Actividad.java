package plataformaDeStreaming.ejercicio34FinalBoss;

import java.time.LocalDate;

public abstract class Actividad {
	private LocalDate fechaIni;
	private String IP;
	
	public Actividad(String IP, LocalDate fechaIni) {
		this.IP = IP;
		this.fechaIni = fechaIni;
	}
	
	public boolean estaEnPeriodo(DateLapse d) {
		return d.includesDate(fechaIni);
	}
	
	public abstract double montoACobrar();

	public String getIP() {
		return IP;
	}
	
}
