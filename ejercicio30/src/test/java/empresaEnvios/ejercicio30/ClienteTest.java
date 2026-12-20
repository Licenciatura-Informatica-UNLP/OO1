package empresaEnvios.ejercicio30;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class ClienteTest {
	Cliente c;
	Cliente c2;
	Local i1;
	Local i2;
	Local i3;
	
	Local i4;
	Local i5;
	Local i6;
	@BeforeEach
	public void setUp() {
		c = new Persona();
		c2 = new Corporativo();
		i1 = new Local(LocalDate.of(2000, 10, 1),10,false);
		i2 = new Local(LocalDate.of(2000, 10, 2),10,false);
		i3 = new Local(LocalDate.of(2000, 10, 3),10,false);

		i4 = new Local(LocalDate.of(2000, 10, 4),10,false);
		i5 = new Local(LocalDate.of(2000, 10, 5),10,false);
		i6 = new Local(LocalDate.of(2000, 10, 6),10,false);

		c.agregarEnvio(i1);
		c.agregarEnvio(i2);
		c.agregarEnvio(i3);
		c.agregarEnvio(i4);
		c.agregarEnvio(i5);
		c.agregarEnvio(i6);
		c2.agregarEnvio(i1);
		c2.agregarEnvio(i2);
		c2.agregarEnvio(i3);
		c2.agregarEnvio(i4);
		c2.agregarEnvio(i5);
		c2.agregarEnvio(i6);
	}

	@Test
	void montoAPagarTestPersona() {
		assertEquals(4000*0.9,c.montoAPagar(LocalDate.of(2000, 10, 2), LocalDate.of(2000, 10, 5)));
	}
	@Test
	void montoAPagarTestCorporativo() {
		assertEquals(4000,c2.montoAPagar(LocalDate.of(2000, 10, 2), LocalDate.of(2000, 10, 5)));
	}
}

