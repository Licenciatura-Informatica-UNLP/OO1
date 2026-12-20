package empresaEnvios.ejercicio30;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class LocalTest {
	Local l;
	Local lRapido;
	@BeforeEach
	void setUp() {
		l = new Local(LocalDate.of(2000, 1, 1),10,false);
		lRapido = new Local(LocalDate.of(2000, 1, 1),10,true);
	}
	
	@Test
	void calcularMontoTest() {
		assertEquals(1000, l.calcularMonto());
		assertEquals(1500, lRapido.calcularMonto());
	}
}
