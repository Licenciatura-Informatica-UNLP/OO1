package empresaEnvios.ejercicio30;

import java.time.LocalDate;

public class Interurbano extends Envio{
	private double distancia;
	
	public Interurbano(LocalDate fecha, double peso, double distancia) {
		super(fecha,peso);
		this.distancia = distancia;
	}
	
	public double calcularMonto() {
		if(distancia < 100) {
			return 20 * peso;
		}
		if(distancia < 500) {
			return 25 * peso;
		}
		return 30 * peso;
	}
}
