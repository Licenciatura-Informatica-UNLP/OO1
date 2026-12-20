package plataformaDeStreaming.ejercicio34FinalBoss;

import java.time.LocalDate;

public class ReproduccionDeVideo extends Actividad {
	private int duracionTotal;
	private int duracionPublicidad;
	
	public ReproduccionDeVideo(int duracionTotal, int duracionPublicidad, String IP, LocalDate fechaIni) {
		super(IP,fechaIni);
		this.duracionPublicidad = duracionPublicidad;
		this.duracionTotal = duracionTotal;
	}
	
	public double montoACobrar() {
		return 10 * this.calcularDuracion();
	}
	
	private int calcularDuracion() {
		return this.duracionTotal - this.duracionPublicidad;
	}
}
