package com.labora.group.sigep.advanced.aplicacion.excepciones;

public class InterfazNoExisteExcepcion extends NoExisteExcepcion {
    private static final String ERROR = "¡Interfaz no existe!";

    public InterfazNoExisteExcepcion() {
        super(ERROR);
    }
}