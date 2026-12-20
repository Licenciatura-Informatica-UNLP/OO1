package empresaEnvios.ejercicio30;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Empresa {
	private List<Cliente> clientes;
	
	public Empresa() {
		clientes = new ArrayList<Cliente>();
	}
	
	public double calcularMonto(LocalDate ini, LocalDate fin, Cliente c) {
		return c.montoAPagar(ini,fin);
	}
	
	public void agregarCliente(Cliente c) {
		clientes.add(c);
	}
}
