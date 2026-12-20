package parciales_2026_1raFechaEJ2;

public class EnvioExpress implements TipoEnvio{
	
	public double calcularCosto(Paquete p) {
		return p.getPeso() * 400 * p.getVolumen() * 1.2 * p.getDistancia();
	}
}
