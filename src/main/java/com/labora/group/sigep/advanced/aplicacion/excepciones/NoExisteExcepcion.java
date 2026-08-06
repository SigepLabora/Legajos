package com.labora.group.sigep.advanced.aplicacion.excepciones;

public class NoExisteExcepcion extends RuntimeException {
    public NoExisteExcepcion(String mensaje) {
        super(mensaje);
    }
}