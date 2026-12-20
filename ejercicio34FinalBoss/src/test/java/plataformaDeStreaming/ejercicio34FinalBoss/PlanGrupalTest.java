package plataformaDeStreaming.ejercicio34FinalBoss;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlanGrupalTest {
	Plan a;
	@BeforeEach 
	void setUp() {
		a = new Grupal(2);
	}
	
	@Test
	void calcularPenalizacionTestIPs() {
		assertEquals(0,a.calcularPenalizacion(1, 1));
		assertEquals(0,a.calcularPenalizacion(2, 2));
		assertEquals(500,a.calcularPenalizacion(3, 3));
	}
	
	@Test
	void calcularPenalizacionTestAntiguedad() {
		assertEquals(500,a.calcularPenalizacion(3, 9));
		assertEquals(500,a.calcularPenalizacion(3, 10));
		assertEquals(0,a.calcularPenalizacion(3, 11));
	}
}
