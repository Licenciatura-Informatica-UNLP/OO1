package GenealogiaSalvaje.ejercicio9;

import java.time.LocalDate;

public class Mamifero {
	private String identificador;
	private String especie;
	private LocalDate fechaDeNacimiento;
	private Mamifero padre;
	private Mamifero madre;
	
	// doy por hecho de que se ingresa un mamifero valido distinto de null
	public boolean tieneComoAncestroA(Mamifero unMamifero) {
		if(madre != null && (madre.equals(unMamifero) || madre.tieneComoAncestroA(unMamifero))) 
			return true;
		if(padre != null && (padre.equals(unMamifero) || padre.tieneComoAncestroA(unMamifero)))
			return true;
		return false;
	}
	public Mamifero(String identificador) {
		this.identificador = identificador;
	}
	public Mamifero getAbueloMaterno() {
		if(madre != null)
			return madre.getPadre();
		else
			return null;
	}
	public Mamifero getAbuelaMaterna() {
		if(madre != null)
			return madre.getMadre();
		else
			return null;
	}
	public Mamifero getAbueloPaterno() {
		if(padre != null)
			return padre.getPadre();
		else
			return null;
	}
	public Mamifero getAbuelaPaterna() {
		if(padre != null)
			return padre.getMadre();
		else
			return null;
	}
	public String getIdentificador() {
		return identificador;
	}
	public void setIdentificador(String identificador) {
		this.identificador = identificador;
	}
	public String getEspecie() {
		return especie;
	}
	public void setEspecie(String especie) {
		this.especie = especie;
	}
	public LocalDate getFechaDeNacimiento() {
		return fechaDeNacimiento;
	}
	public void setFechaDeNacimiento(LocalDate fechaDeNacimiento) {
		this.fechaDeNacimiento = fechaDeNacimiento;
	}
	public Mamifero getPadre() {
		return padre;
	}
	public void setPadre(Mamifero padre) {
		this.padre = padre;
	}
	public Mamifero getMadre() {
		return madre;
	}
	public void setMadre(Mamifero madre) {
		this.madre = madre;
	}
}