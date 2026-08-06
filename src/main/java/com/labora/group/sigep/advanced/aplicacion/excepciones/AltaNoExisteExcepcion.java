package com.labora.group.sigep.advanced.aplicacion.excepciones;

public class AltaNoExisteExcepcion extends NoExisteExcepcion {
    private static final String ERROR = "¡Alta no existe!";

    public AltaNoExisteExcepcion() {
        super(ERROR);
    }
}