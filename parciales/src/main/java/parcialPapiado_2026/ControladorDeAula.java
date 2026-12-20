package parcialPapiado_2026;

public class ControladorDeAula {
	private Dispositivo Dinicial;
	
	public ControladorDeAula(Dispositivo d) {
		this.Dinicial = d;
	}
	
	public void activarTodo() {
		this.Dinicial.activar();
	}
	public void desactivarTodo() {
		this.Dinicial.desactivar();
	}
}
