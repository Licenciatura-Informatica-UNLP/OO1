package empresaEnvios.ejercicio30;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Cliente {
	private String nombre;
	private String direccion;
	private List<Envio> envios;
	
	public Cliente() {
		envios = new ArrayList<Envio>();
	}
	public void agregarEnvio(Envio e) {
		envios.add(e);
	}
	public double montoAPagar(LocalDate ini, LocalDate fin) {
		return envios.stream()
				.filter(e -> e.estaEnPeriodo(ini, fin))
				.mapToDouble(e -> e.calcularMonto())
				.sum();
	}
}
