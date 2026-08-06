package com.labora.group.sigep.advanced.aplicacion.excepciones;

public class SigepExcepcion extends RuntimeException {
    public SigepExcepcion(String mensaje) {
        super(mensaje);
    }
}