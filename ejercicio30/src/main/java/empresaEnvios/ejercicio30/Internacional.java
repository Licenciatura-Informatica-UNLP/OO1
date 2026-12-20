package empresaEnvios.ejercicio30;

import java.time.LocalDate;

public class Internacional extends EnvioRapido {
	private String pais = "pais generico";
	
	public Internacional(LocalDate fecha, double peso, boolean rapido) {
		super(fecha,peso,rapido);
	}
	
	public double calcularMonto() {
		double extra = 0;
		if(this.rapido) {
			extra = 800;
		}
		if(this.peso <= 1000) {
			return 5000 + extra + 10 * peso;
		}
		return 5000 + extra + 12 * peso;
	}
}
