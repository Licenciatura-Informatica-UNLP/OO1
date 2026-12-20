package ClienteDeCorreo.Ejercicio17;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Carpeta {
	private List<Email> emails;
	private String nombre;
	public Carpeta(String nombre) {
		emails = new ArrayList<Email>();
		this.nombre = nombre;
	}
	public String getNombre() {
		return nombre;
	}
	public void mover(Email e, Carpeta destino) {
		this.removerEmail(e);
		destino.agregarEmail(e);
	}
	public void agregarEmail(Email e) {
		emails.add(e);
	}
	public void removerEmail(Email e) {
		emails.remove(e);
	}
	public List<Email> getEmails(){
		return emails;
	}
	public Email buscar(String texto) {
		return emails.stream()
				.filter(e -> e.contieneTexto(texto))
				.findFirst().orElse(null);
	}
	public int espacioOcupado() {
		return emails.stream()
				.mapToInt(e -> e.getPeso())
				.sum();
	}
	public int cantidadDeEmails() {
		return emails.size();
	}
}
