package plataformaDeStreaming.ejercicio34FinalBoss;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class actividadTest {
	Actividad a1;
	Actividad a2;
	Actividad a3;
	Actividad a4;
	Actividad a5;

	DateLapse d;
	@BeforeEach
	void setUp() {
		a1 = new SesionDeJuego(1,"1",LocalDate.of(2000, 3, 1));
		a2 = new SesionDeJuego(1,"1",LocalDate.of(2000, 3, 2));
		a3 = new SesionDeJuego(1,"1",LocalDate.of(2000, 3, 3));
		a4 = new SesionDeJuego(1,"1",LocalDate.of(2000, 3, 4));
		a5 = new SesionDeJuego(1,"1",LocalDate.of(2000, 3, 5));

		d = new DateLapse(LocalDate.of(2000, 3, 2), LocalDate.of(2000, 3, 4));
	}
	
	@Test
	void estaEnPeriodoTest() {
		assertFalse(a1.estaEnPeriodo(d));
		assertTrue(a2.estaEnPeriodo(d));
		assertTrue(a3.estaEnPeriodo(d));
		assertTrue(a4.estaEnPeriodo(d));
		assertFalse(a5.estaEnPeriodo(d));

	}
}
