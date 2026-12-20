package parciales_2026_1raFechaEJ2;

public class EnvioInternacional extends EnvioEstandar{

	public double calcularCosto(Paquete p) {
		return (super.calcularCosto(p) * 1.80) + 2000;
	}
}
