package empresaEnvios.ejercicio30;

import java.time.LocalDate;

public class Persona extends Cliente{
	private int dni;
	
	public double montoAPagar(LocalDate ini, LocalDate fin) {
		return super.montoAPagar(ini,fin) * 0.90;
	}
}
