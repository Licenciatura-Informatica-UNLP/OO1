package ClienteDeCorreo.Ejercicio17;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Email {                             
	private List<Archivo> archivos;
	private String titulo;
	private String cuerpo;
	private String fecha;
	public Email(String cuerpo, String titulo,LocalDate fecha) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		archivos = new ArrayList<Archivo>();
		this.cuerpo = cuerpo;
		this.titulo = titulo;
		this.fecha = fecha.format(formatter);
	}
	public String getTitulo() {
		return titulo;
	}
	public String getCuerpo() {
		return cuerpo;
	}
	public List<Archivo> adjuntos(){
		return archivos;
	}
	public boolean contieneTexto(String texto) {
		return texto.contains(titulo) || texto.contains(cuerpo);
	}
	public int getPeso() {
		return archivos.stream()
				.mapToInt(a -> a.tamanio())
				.sum() + titulo.length()+ cuerpo.length();
	}
	public void agregarAdjunto(Archivo a) {
		archivos.add(a);
	}
}
