package caca;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

public class Empleado {
    private String nombre;
    private LocalDate fechaNacimiento;
    private Integer cantidadHijos;
    private Boolean tieneConyuge;
    private List<Contrato> contratos;

    public Empleado(String nombre, LocalDate fechaNacimiento, Integer cantidadHijos, Boolean tieneConyuge) {
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.cantidadHijos = cantidadHijos;
        this.tieneConyuge = tieneConyuge;
        this.contratos = new ArrayList<>();
    }

    public void agregarContrato(Contrato contrato) {
        this.contratos.add(contrato);
    }

    public Contrato obtenerContratoActivo() {
        for (Contrato contrato : contratos) {
            if (contrato.estaVigente()) {
                return contrato;
            }
        }
        return null;
    }

    public Integer calcularAntiguedad() {
        if (contratos.isEmpty()) {
            return 0;
        }
        // Se calcula la antigüedad en la empresa desde el inicio del primer contrato
        LocalDate fechaIngreso = contratos.get(0).getFechaInicio();
        return Period.between(fechaIngreso, LocalDate.now()).getYears();
    }

    public Integer cantidadHijos() {
        return this.cantidadHijos;
    }

    public Boolean tieneConyuge() {
        return this.tieneConyuge;
    }
}