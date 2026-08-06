package com.labora.group.sigep.advanced.aplicacion.excepciones;

public class ArchivoVacioExcepcion extends SigepExcepcion {
    private static final String ERROR = "¡Archivo está vació!";

    public ArchivoVacioExcepcion() {
        super(ERROR);
    }
}