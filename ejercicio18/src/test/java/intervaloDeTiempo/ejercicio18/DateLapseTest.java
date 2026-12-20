package intervaloDeTiempo.ejercicio18;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DateLapseTest {
	private DateLapse lapso;
	@BeforeEach
	void setUp() {
		lapso = new DateLapse(LocalDate.of(2000, 1, 1),LocalDate.of(2000, 1, 3));
	}
	@Test
	void sizeInDaysTest() {
		assertEquals(2, lapso.sizeInDays());
	}
	@Test
	void sizeInDaysMismoTest() {
		DateLapse hola = new DateLapse(LocalDate.now(),LocalDate.now());
		assertEquals(0,hola.sizeInDays());
	}
	@Test
	void includesDateTest() {
		assertTrue(lapso.includesDate(LocalDate.of(2000, 1, 2)));
		assertFalse(lapso.includesDate(LocalDate.of(2000, 1, 4)));
	}
	@Test
	void includesDateBordeTest() {
		assertTrue(lapso.includesDate(LocalDate.of(2000, 1, 3)));
	}
}
