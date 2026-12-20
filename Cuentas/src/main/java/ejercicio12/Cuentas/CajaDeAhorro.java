package ejercicio12.Cuentas;

public class CajaDeAhorro extends Cuenta {
	
	protected boolean puedeExtraer(double monto) {
		return(monto + this.calcularAdicional(monto) <= this.getSaldo());
	}
	public void depositar(double monto) {
		super.depositar(monto - this.calcularAdicional(monto));
	}
	public boolean extraer(double monto) {
		return super.extraer(monto + this.calcularAdicional(monto));
	}
	public boolean transferirACuenta(double monto, Cuenta cuenta) {
		return super.transferirACuenta(monto + this.calcularAdicional(monto), cuenta);
	}
	public double calcularAdicional(double monto) {
		return monto * 0.02;
	}
}
