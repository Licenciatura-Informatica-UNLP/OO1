package empresaEnvios.ejercicio30;

import java.time.LocalDate;

public class Local extends EnvioRapido {
	
	public Local(LocalDate fecha, double peso, boolean rapido) {
		super(fecha,peso,rapido);
	}
	public double calcularMonto() {
		if( this.rapido)
			return 1000 + 500;
		return 1000;
	}
}
