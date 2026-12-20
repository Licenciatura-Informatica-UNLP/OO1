package ClienteDeCorreo.Ejercicio17;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
public class ClienteDeCorreoTest {
	private ClienteDeCorreo cliente1;
	private ClienteDeCorreo cliente2;

	private Carpeta carpeta1;
	private Carpeta carpeta2;
	private Email email1;
	private Email email2;
	private Archivo archivo1;
	
	@BeforeEach
	void setUp() {
		cliente1 = new ClienteDeCorreo();
		carpeta1 = new Carpeta("carpeta1");
		carpeta2 = new Carpeta("carpeta2");
		cliente2 = new ClienteDeCorreo();
		email1 = new Email("email1","email1");
		email2 = new Email("email2","email1");
		archivo1 = new Archivo("archivo1");

		cliente1.recibir(email1);
		carpeta1.agregarEmail(email2);
		cliente1.agregarCarpeta(carpeta1);
		cliente2.agregarCarpeta(carpeta2);
		email1.agregarAdjunto(archivo1);
	}
	
	@Test
	public void buscarConEmailsTest() {
		assertEquals(email2, cliente1.buscar("email2"));
	}
	@Test
	public void buscarSinEmailsTest() {
		assertEquals(null, cliente2.buscar("email2"));
	}
	@Test
	void buscarMultiplesOpciones() {
		assertEquals(email1, cliente1.buscar("email1"));
	}
	@Test
	public void espacioOcupadoConEmails() {
		assertEquals(32,cliente1.espacioOcupado());
	}
	@Test
	public void espacioOcupadoSinEmails() {
		assertEquals(0,cliente2.espacioOcupado());
	}
	@Test
	void moverACarpetaDeOtroCliente() {
		carpeta1.mover(email2, carpeta2);
		assertFalse(carpeta1.getEmails().contains(email2),"no debe haber nada");
		assertEquals(0,carpeta1.getEmails().size());
		assertTrue(carpeta2.getEmails().contains(email2),"aqui esta el email");
		assertEquals(1,carpeta2.getEmails().size());
	}
	@Test
	void moverALaMismaCarpeta() {
	    // Act: Origen y destino son la misma carpeta
	    carpeta1.mover(email2, carpeta1);
	    
	    // Assert: Sigue estando ahí y no se duplicó
	    assertTrue(carpeta1.getEmails().contains(email2));
	    assertEquals(1, carpeta1.getEmails().size());
	}
}
