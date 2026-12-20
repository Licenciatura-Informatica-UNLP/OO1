package ClienteDeCorreo.Ejercicio17;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ClienteDeCorreo {
	private List<Carpeta> carpetas;
	private Carpeta inbox;
	
	public ClienteDeCorreo() {
		carpetas = new ArrayList<Carpeta>();
		inbox = new Carpeta("inbox");
		carpetas.add(inbox);
	}
	public void recibir(Email e) {
		inbox.agregarEmail(e);
	}
	
	public Email buscar(String texto) {
		return carpetas.stream()
				.map(c -> c.buscar(texto))
				.filter(email -> email != null)
				.findFirst()
				.orElse(null);
	}
	public int espacioOcupado() {
		return carpetas.stream()
				.mapToInt(c -> c.espacioOcupado())
				.sum();
	}
	public void agregarCarpeta(Carpeta c) {
		carpetas.add(c);
	}
	public int cantidadDeEmails() {
		return carpetas.stream()
			.mapToInt(c -> c.cantidadDeEmails())
			.sum();
	}
	
	public Bag<String,int> cantidadDeEmailsPorCategoria() {
		
	}
}
