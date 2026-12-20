package interfacesComoTipos.ejercicio29;

public class SUBE {
	public double saldo;
	
	public boolean autorizarPago(double monto) {
		return monto <= saldo;
	}
	public void pagar(double monto) {
		saldo -= monto;
	}
	public boolean recargar(double monto, IMetodoDePago metodo) {
		if(metodo.autorizarPago(monto)) {
			saldo = saldo + monto;
			metodo.pagar(monto);
			return true;
		}
		return false;
	}
}
