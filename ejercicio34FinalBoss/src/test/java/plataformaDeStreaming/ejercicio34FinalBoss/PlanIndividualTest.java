package plataformaDeStreaming.ejercicio34FinalBoss;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PlanIndividualTest {
	Plan a;
	@BeforeEach
	void setUp() {
		a = new Individual(1);
	}
	
	@Test
	void calcularPenalizacionTestIPs() {
		assertEquals(0,a.calcularPenalizacion(0, 1));
		assertEquals(0,a.calcularPenalizacion(1, 1));
		assertEquals(300,a.calcularPenalizacion(2, 1));

	}
	
}
