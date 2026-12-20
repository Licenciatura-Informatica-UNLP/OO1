package parciales_2026_1raFechaEJ2;

public class EnvioEstandar implements TipoEnvio{
	
	public double calcularCosto(Paquete p) {
		return p.getPeso() * 150 * p.getVolumen() * 0.5;
	}
}
