package com.labora.group.sigep.advanced.presentacion.controlador.excepciones;

import com.labora.group.sigep.advanced.aplicacion.excepciones.SigepExcepcion;

public class LegajoInterfazNoEncontrada extends SigepExcepcion {
    private static final String ERROR = "¡Interfaz no existe!";

    public LegajoInterfazNoEncontrada() {
        super(ERROR);
    }
}