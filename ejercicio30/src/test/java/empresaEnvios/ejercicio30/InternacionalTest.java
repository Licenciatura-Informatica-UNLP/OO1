package empresaEnvios.ejercicio30;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Test;
public class InternacionalTest {
	Internacional i999;
	Internacional i1000;
	Internacional i1001;
	
	Internacional i999r;
	Internacional i1000r;
	Internacional i1001r;
	@BeforeEach
	void setUp() {
		i999 = new Internacional(LocalDate.now(),999,false);
		i1000 = new Internacional(LocalDate.now(),1000,false);
		i1001 = new Internacional(LocalDate.now(),1001,false);

		i999r = new Internacional(LocalDate.now(),999,true);
	}
	
	@Test
	void calcularMontoTest1000() {
		assertEquals(5000 + 10 * 999,i999.calcularMonto());
		assertEquals(5000 + 10 * 1000,i1000.calcularMonto());
		assertEquals(5000 + 12 * 1001,i1001.calcularMonto());
	}
	@Test
	void calcularMontoTestRapido() {
		assertEquals(5000 + 10 * 999 + 800,i999r.calcularMonto());
	}
}
