package com.labora.group.sigep.advanced.dominio.constantes;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum Errores {
    NO_EXISTE_EMPLEADO("No existe empleado"),
    NO_EXISTE_LEGAJO_TIPO("No existe tipo de legajo"),
    NO_EXISTE_LEGAJO_CONTENIDO("No existe contenido de legajo"),
    NO_EXISTE_REGIMEN_LABORAL("No existe régimen laboral"),
    NO_EXISTE_TIPO_SEDE("No existe tipo sede");

    private final String mensaje;

    public RuntimeException generar() {
        return new RuntimeException(mensaje);
    }
}