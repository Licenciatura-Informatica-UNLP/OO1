package plataformaDeStreaming.ejercicio34FinalBoss;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SesionDeJuego extends Actividad{
	private int duracion;
	private List<Item> Items;
	
	public SesionDeJuego(int duracion, String IP, LocalDate fechaIni) {
		super(IP,fechaIni);
		this.duracion = duracion;
		this.Items = new ArrayList<Item>();
	}
	
	public double montoACobrar() {
		double total = 0;
		if(duracion > 360) {
			total = Items.stream()
				.mapToDouble(i -> i.calcularCosto())
				.sum();
		}
		return total;
	}
	public void agregarItem(Item i) {
		Items.add(i);
	}
}
