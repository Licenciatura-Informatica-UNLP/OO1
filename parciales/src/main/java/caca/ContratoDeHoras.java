package caca;

import java.time.LocalDate;

public class ContratoDeHoras extends Contrato {
    private double valorHora;
    private Integer horasMensuales;
    private LocalDate fechaFin;

    public ContratoDeHoras(LocalDate fechaInicio, double valorHora, Integer horasMensuales, LocalDate fechaFin) {
        super(fechaInicio);
        this.valorHora = valorHora;
        this.horasMensuales = horasMensuales;
        this.fechaFin = fechaFin;
    }

    @Override
    public double calcularSueldoBasico(Empleado empleado) {
        return valorHora * horasMensuales;
    }

    @Override
    public boolean estaVigente() {
        LocalDate hoy = LocalDate.now();
        // Está vigente si hoy es igual o posterior al inicio y no ha superado la fecha de fin
        return !hoy.isBefore(fechaInicio) && !hoy.isAfter(fechaFin);
    }
}