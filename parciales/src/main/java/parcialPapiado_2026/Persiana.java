package parcialPapiado_2026;

import java.time.LocalDate;

public class Persiana extends Dispositivo {
	private LocalDate ultimoMantenimiento;
	private int cantidadAperturas;
	
	public void activar() {
		if(!this.estaActivado()) {
			this.cantidadAperturas++;
			super.activar();
		}
	}
	
	public void realizarMantenimiento() {
		this.ultimoMantenimiento = LocalDate.now();
		this.cantidadAperturas = 0;
	}
}
