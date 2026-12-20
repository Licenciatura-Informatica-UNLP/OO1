package plataformaDeStreaming.ejercicio34FinalBoss;

public class Grupal extends Plan{
	public Grupal(int IPlimite) {
		super(IPlimite);
	}
	
	public double calcularPrecioBase() {
		return 800 * this.IPlimite;
	}
	
	public double calcularPenalizacion(int IPs , int antiguedad) {
		double total = 0;
		if(this.IPlimite < IPs && antiguedad <= 10) {
			total += (IPs - this.IPlimite) * 500;
		}
		return total;
	}
}
