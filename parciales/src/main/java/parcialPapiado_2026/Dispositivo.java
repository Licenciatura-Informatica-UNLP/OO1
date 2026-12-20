package parcialPapiado_2026;

import java.util.ArrayList;
import java.util.List;

public abstract class Dispositivo {
	private boolean activado;
	private List<Dispositivo> vecinos;
	
	public Dispositivo() {
		this.activado = false;
		this.vecinos = new ArrayList<Dispositivo>();
	}
	public void activar() {
		if(!this.activado) {
			this.activado = true;
			vecinos.stream().forEach(v -> v.activar());
		}
	}
	public void desactivar() {
		if(this.activado) {
			this.activado = false;
			vecinos.stream().forEach(v -> v.desactivar());
		}
	}
	public void agregarVecino(Dispositivo d) {
		if(d != this && !vecinos.contains(d)) {
			this.vecinos.add(d);
			d.vecinos.add(this);
		}
	}
	public boolean estaActivado() {
		return this.activado;
	}
}
