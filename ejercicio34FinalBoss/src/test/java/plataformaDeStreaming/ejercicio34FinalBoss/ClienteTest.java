/*package plataformaDeStreaming.ejercicio34FinalBoss;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class ClienteTest {
	Cliente c;
	Actividad Actividad4;
	Actividad Actividad5;
	Actividad Actividad6;
	Actividad Actividad29;
	Actividad Actividad30;
	Actividad Actividad31;
	DateLapse d;
	Plan planG;
	Plan planI;
	@BeforeEach
	void setUp() {
		 d = new DateLapse(LocalDate.of(2000, 1, 5), LocalDate.of(2000, 12, 30));
		c = new Cliente(LocalDate.now());
		planG = new Grupal(2);
		planI = new Individual(1);
		Actividad4 = new SesionDeJuego(1,"fdlkasj",LocalDate.of(2000, 1, 4));
		Actividad5 = new SesionDeJuego(1,"fsdaffasdfsdfsdf",LocalDate.of(2000, 1, 5));
		Actividad6 = new SesionDeJuego(1,"a",LocalDate.of(2000, 1, 6));
		Actividad29 = new SesionDeJuego(1,"fdsaf",LocalDate.of(2000, 12, 29));
		Actividad30 = new SesionDeJuego(1,"dfds",LocalDate.of(2000, 12, 30));
		Actividad31 = new SesionDeJuego(1,"dfs",LocalDate.of(2000, 12, 31));
	}
	
	@Test
	void CalcularPenalizacionGrupalTest() {
		c.setPlan(planG);
		c.setActividad(Actividad4);
		assertEquals(0, c.montoPenalizacion(d));
		c.setActividad(Actividad5);
		assertEquals(0, c.montoPenalizacion(d));
		c.setActividad(Actividad6);
		assertEquals(0, c.montoPenalizacion(d));
		
		c.setActividad(Actividad29);
		assertEquals(500, c.montoPenalizacion(d));
		c.setActividad(Actividad30);
		assertEquals(1000, c.montoPenalizacion(d));
		c.setActividad(Actividad31);
		assertEquals(1000, c.montoPenalizacion(d));
	}
}
*/
package plataformaDeStreaming.ejercicio34FinalBoss;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ClienteTest {
	private Cliente cliente;
	private DateLapse lapso;
	private Plan planGrupal;
	
	@BeforeEach
	void setUp() {
		lapso = new DateLapse(LocalDate.of(2000, 1, 5), LocalDate.of(2000, 12, 30));
		// OJO: Es mejor que la fecha de alta sea anterior a las actividades
		cliente = new Cliente(LocalDate.of(2025, 1, 1)); 
		planGrupal = new Grupal(2);
		cliente.setPlan(planGrupal);
	}
	
	@Test
	void testMontoPenalizacionExcluyeActividadesFueraDeLapso() {
		// Día anterior al inicio (borde exterior) y día posterior al fin (borde exterior)
		cliente.setActividad(new SesionDeJuego(1, "IP_1", LocalDate.of(2000, 1, 4)));
		cliente.setActividad(new SesionDeJuego(1, "IP_2", LocalDate.of(2000, 12, 31)));
		
		assertEquals(0, cliente.montoPenalizacion(lapso));
	}

	@Test
	void testMontoPenalizacionJustoEnElLimiteDeIPs() {
		// Día de inicio exacto y un día en el medio (2 IPs distintas, límite es 2)
		cliente.setActividad(new SesionDeJuego(1, "IP_1", LocalDate.of(2000, 1, 5)));
		cliente.setActividad(new SesionDeJuego(1, "IP_2", LocalDate.of(2000, 1, 6)));
		
		assertEquals(0, cliente.montoPenalizacion(lapso));
	}

	@Test
	void testMontoPenalizacionSuperaLimiteDeIPs() {
		// Límite es 2. Agregamos 3 IPs distintas dentro del lapso.
		cliente.setActividad(new SesionDeJuego(1, "IP_1", LocalDate.of(2000, 1, 5)));
		cliente.setActividad(new SesionDeJuego(1, "IP_2", LocalDate.of(2000, 1, 6)));
		// Borde exacto de fecha final con una IP nueva
		cliente.setActividad(new SesionDeJuego(1, "IP_3", LocalDate.of(2000, 12, 30)));

		// 1 IP extra * $500 = $500
		assertEquals(500, cliente.montoPenalizacion(lapso));
	}
}
