package plataformaDeStreaming.ejercicio34FinalBoss;

public abstract class Plan {
	protected int IPlimite;
	
	public Plan(int IPlimite) {
		this.IPlimite = IPlimite;
	}
	
	public abstract double calcularPrecioBase();
	public abstract double calcularPenalizacion(int IPs, int antiguedad);
}
