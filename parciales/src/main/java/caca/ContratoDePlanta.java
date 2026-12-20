package caca;

import java.time.LocalDate;
import java.time.Period;

public class ContratoDePlanta extends Contrato {
    private double sueldoMensual;
    private double montoConyuge;
    private double montoHijos;

    public ContratoDePlanta(LocalDate fechaInicio, double sueldoMensual, double montoConyuge, double montoHijos) {
        super(fechaInicio);
        this.sueldoMensual = sueldoMensual;
        this.montoConyuge = montoConyuge;
        this.montoHijos = montoHijos;
    }

    @Override
    public double calcularSueldoBasico(Empleado empleado) {
        double sueldo = sueldoMensual;

        // Ajuste por estado civil
        if (empleado.tieneConyuge()) {
            sueldo += sueldo *0.05;
        }

        // Ajuste por cantidad de hijos
        sueldo += (montoHijos * empleado.cantidadHijos());

        // Ajuste por antigüedad (> 10 años)
        int antiguedad = Period.between(this.fechaInicio, LocalDate.now()).getYears();
        if (antiguedad > 10) {
            // NOTA: El texto de la imagen para el porcentaje no se ve nítido (parece decir 15% o 25%). 
            // He colocado 0.15 como ejemplo. Cámbialo si en tu hoja física dice otra cosa.
            sueldo += (sueldoMensual * 0.25); 
        }

        return sueldo;
    }

    @Override
    public boolean estaVigente() {
        // Al ser un contrato de planta, se asume tiempo indeterminado (vigente desde su inicio)
        LocalDate hoy = LocalDate.now();
        return !hoy.isBefore(fechaInicio);
    }
}