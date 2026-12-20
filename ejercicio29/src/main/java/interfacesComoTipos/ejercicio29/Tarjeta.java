package interfacesComoTipos.ejercicio29;

import java.time.LocalDate;
import java.util.List;

public class Tarjeta implements IMetodoDePago{
	private String numero;
	private String titular;
	private LocalDate vencimiento;
	private List<Compra> compras;
	
	public boolean autorizarPago(double monto) {
		return vencimiento.isAfter(LocalDate.now());
	}
	public void pagar(double monto) {
		compras.add(new Compra(LocalDate.now(), monto));
	}
}
