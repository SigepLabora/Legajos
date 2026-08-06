package com.labora.group.sigep.advanced.dominio.constantes;

import lombok.AllArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@ToString
public enum LegajoTipoEnum {
    PERSONAL(1, "LEGAJO PERSONAL DE TRABAJADORES"),
    EXPEDIENTES_JUDICIALES(2, "LEGAJO DE EXPEDIENTES JUDICIALES"),
    PENSIONISTAS_PARA_EL_MEF(3, "LEGAJO PENSIONISTAS PARA EL MEF");

    private final int id;
    private final String valor;

    public int id() {
        return id;
    }

    public String valor() {
        return valor;
    }
}