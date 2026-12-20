package ar.edu.unlp.info.oo1;

public class Producto {
    private double peso;
    private double precioPorKilo;
    private String descripcion;

    public Producto(String descripcion, double peso, double precioPorKilo) {
        this.peso = peso;
        this.precioPorKilo = precioPorKilo;
        this.descripcion = descripcion;
    }

    public double getPrecioPorKilo() {
        return this.precioPorKilo;
    }

    public double getPeso() {
        return this.peso;
    }

    public double getPrecio() {
        return getPeso() * getPrecioPorKilo();
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public void setPrecioPorKilo(double precioPorKilo) {
        this.precioPorKilo = precioPorKilo;
    }
}
