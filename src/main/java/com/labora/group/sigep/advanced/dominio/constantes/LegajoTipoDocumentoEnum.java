package com.labora.group.sigep.advanced.dominio.constantes;

import lombok.RequiredArgsConstructor;
import lombok.ToString;

@ToString
@RequiredArgsConstructor
public enum LegajoTipoDocumentoEnum {
    COPIA_SIMPLE(1, "Copia Simple", "Copia"),
    COPIA_FEDATEADA(2, "Copia Fedateada", "Autenticada");

    private final int id;
    private final String descripcion;
    private final String abreviatura;

    public int id() {
        return this.id;
    }

    public String descripcion() {
        return this.descripcion;
    }

    public String abreviatura() {
        return this.abreviatura;
    }
}