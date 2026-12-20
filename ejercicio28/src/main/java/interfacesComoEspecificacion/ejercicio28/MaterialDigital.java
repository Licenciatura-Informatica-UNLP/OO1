package interfacesComoEspecificacion.ejercicio28;

public abstract class MaterialDigital extends Material implements IDescargable {
	private String nombreArchivo;
	private double pesoArchvio;
	
	public String enlaceDeDescarga() {
		return "https://biblioteca.example.org/descargas/" + this.getCarpeta() + this.nombreArchivo;
	}
	
	public double tamanioEnMB() {
		return this.pesoArchvio;
	}

	public String getNombreArchivo() {
		return nombreArchivo;
	}

	public void setNombreArchivo(String nombreArchivo) {
		this.nombreArchivo = nombreArchivo;
	}
	
	protected abstract String getCarpeta();
}
