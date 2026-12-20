package plataformaDeStreaming.ejercicio34FinalBoss;

public class Item {
	private String nombre;
	private int cantidad;
	private double precio;
	
	public double calcularCosto() {
		return precio * cantidad;
	}
}
