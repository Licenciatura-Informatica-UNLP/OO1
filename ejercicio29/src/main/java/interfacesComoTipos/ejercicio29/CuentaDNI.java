package interfacesComoTipos.ejercicio29;

public class CuentaDNI implements IMetodoDePago{
	private String sucursal;
	private String numero;
	private double saldo;
	
	public boolean autorizarPago(double monto) {
		return this.saldo >= monto;
	}
	
	public void pagar(double monto) {
		this.saldo = this.saldo - monto;
	}
}
