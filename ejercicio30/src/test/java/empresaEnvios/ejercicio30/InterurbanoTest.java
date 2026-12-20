package empresaEnvios.ejercicio30;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Test;
public class InterurbanoTest {
	Interurbano i99;
	Interurbano i100;
	Interurbano i101;
	
	Interurbano i499;
	Interurbano i500;
	Interurbano i501;
	/*
	 * public double calcularMonto() {
		if(distancia < 100) {
			return 20 * peso;
		}
		if(distancia < 500) {
			return 25 * peso;
		}
		return 30 * peso;
	}
	 */
	@BeforeEach
	void setUp() {
		i99 = new Interurbano(LocalDate.now(),10,99);
		i100 = new Interurbano(LocalDate.now(),10,100);
		i101 = new Interurbano(LocalDate.now(),10,101);

		i499 = new Interurbano(LocalDate.now(),10,499);
		i500 = new Interurbano(LocalDate.now(),10,500);
		i501 = new Interurbano(LocalDate.now(),10,501);
	}
	
	@Test
	void calcularMontoTest100() {
		assertEquals(200, i99.calcularMonto());
		assertEquals(250, i100.calcularMonto());
		assertEquals(250, i101.calcularMonto());

	}
	@Test
	void calcularMontoTest500() {
		assertEquals(250,i499.calcularMonto());
		assertEquals(300,i500.calcularMonto());
		assertEquals(300,i501.calcularMonto());

	}
}
