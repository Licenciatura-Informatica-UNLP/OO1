package caca;

import java.time.LocalDate;

public abstract class Contrato {
    protected LocalDate fechaInicio;

    public Contrato(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public abstract double calcularSueldoBasico(Empleado empleado);

    public abstract boolean estaVigente();
    
    public LocalDate getFechaInicio() {
        return this.fechaInicio;
    }
}