package ejercicio12.Cuentas;

public class CuentaCorriente extends Cuenta{
	private double descubierto;
	
	public CuentaCorriente() {
		super();
		this.descubierto = 0;
	}
	
	public double getDescubierto() {
		return this.descubierto;
	}
	public void setDescubierto(double descubierto) {
		this.descubierto = descubierto;
	}
	protected boolean puedeExtraer(double monto) {
		if(monto <= this.getSaldo() + descubierto) {
			return true;
		}
		return false;
	}
}
