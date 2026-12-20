package ejercicio12.Cuentas;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CuentaTest {
	private CajaDeAhorro ahorro;
	private CajaDeAhorro ahorro2;
	private CuentaCorriente corriente;
	
	@BeforeEach
	public void setUp() {
		ahorro = new CajaDeAhorro();
		ahorro2 = new CajaDeAhorro();
		corriente = new CuentaCorriente();
		ahorro.depositar(100);
	}
	@Test
	public void testTransferirAhorro() {
		assertEquals(true, ahorro.transferirACuenta(50, ahorro2));
		assertEquals(47, ahorro.getSaldo());
		assertEquals(49, ahorro2.getSaldo());
	}
	@Test
	public void testDepositarAhorro() {
		assertEquals(98, ahorro.getSaldo());
	}
	
	@Test
	public void testExtraerAhorro() {
		assertEquals(false, ahorro.extraer(98));
		assertEquals(true, ahorro.extraer(50));
		assertEquals(47, ahorro.getSaldo());
	}
	
	
}
