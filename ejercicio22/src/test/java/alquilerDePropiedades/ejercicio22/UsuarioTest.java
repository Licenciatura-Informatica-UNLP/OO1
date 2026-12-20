package alquilerDePropiedades.ejercicio22;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
public class UsuarioTest {
	Usuario u;
	Propiedad p;
	Reserva r;
	DateLapse t;
	
	@BeforeEach
	void setUp(){
		u = new Usuario("pepe", "calle 1", 1);
		p = new Propiedad("fsdf", "lfsjdlkaf", 1, new PoliticaFlexible());
		t = new DateLapse(LocalDate.of(2026,10,10), LocalDate.of(2026, 10, 12));
	}
	
	@Test
	public void crearReservaTestExitosa() {
		DateLapse t1 = new DateLapse(LocalDate.of(2026,10,13), LocalDate.of(2026, 10, 14));
		DateLapse t2 = new DateLapse(LocalDate.of(2026,10,8), LocalDate.of(2026, 10, 9));
		assertTrue(u.crearReserva(p, t));
		assertTrue(u.crearReserva(p, t1));
		assertTrue(u.crearReserva(p, t2));
	}
	
}
