package parcialPapiado_2026;

import java.time.LocalDate;

public class Lampara extends Dispositivo {
	private LocalDate fechaDeColocacion;
	private double consumoKwH;
	
	public double estimarConsumo(int horas) {
		return horas * this.consumoKwH;
	}
}
