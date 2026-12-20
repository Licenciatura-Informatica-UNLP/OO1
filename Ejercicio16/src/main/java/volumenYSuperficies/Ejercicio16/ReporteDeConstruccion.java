package volumenYSuperficies.Ejercicio16;

import java.util.ArrayList;
import java.util.List;

public class ReporteDeConstruccion {
	private List<Pieza> Piezas;
	public ReporteDeConstruccion() {
		Piezas = new ArrayList<Pieza>();
	}
	public double volumenDeMaterial(String material) {
		return Piezas.stream()
			.filter(p -> p.getMaterial().equals(material))
			.mapToDouble(p -> p.calcularVolumen())
			.sum();
	}
	public double superficieDeColor(String color) {
		return Piezas.stream()
				.filter(p -> p.getColor().equals(color))
				.mapToDouble(p -> p.calcularSuperficie())
				.sum();
	}
	public void agregarPieza(Pieza p) {
		Piezas.add(p);
	}
}
