package com.labora.group.sigep.advanced.aplicacion.excepciones;

public class EmpleadoNoExisteExcepcion extends NoExisteExcepcion {
    private static final String ERROR = "¡Empleado no existe!";

    public EmpleadoNoExisteExcepcion() {
        super(ERROR);
    }
}