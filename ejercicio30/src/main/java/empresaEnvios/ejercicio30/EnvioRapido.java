package empresaEnvios.ejercicio30;

import java.time.LocalDate;

public abstract class EnvioRapido extends Envio{
	protected boolean rapido;
	
	public EnvioRapido(LocalDate fecha, double peso, boolean rapido) {
		super(fecha,peso);
		this.rapido = rapido;
	}
}
