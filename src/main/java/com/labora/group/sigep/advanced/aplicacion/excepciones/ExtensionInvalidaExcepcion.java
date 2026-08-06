package com.labora.group.sigep.advanced.aplicacion.excepciones;

public class ExtensionInvalidaExcepcion extends SigepExcepcion {
    private static final String ERROR = "¡Extensión del archivo es inválida!";

    public ExtensionInvalidaExcepcion() {
        super(ERROR);
    }
}