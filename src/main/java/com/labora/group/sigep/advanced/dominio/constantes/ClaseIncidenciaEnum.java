package com.labora.group.sigep.advanced.dominio.constantes;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum ClaseIncidenciaEnum {
    VACACIONES(1),
    DESCANSOS_MEDICOS(2),
    SUBSIDIOS(3),
    PERMISOS(4),
    LICENCIAS(5),
    SANCIONES(6),
    COMISIONES(7),
    SOBRETIEMPO(8),
    COMPENSACION(9),
    VACACIONES_ADELANTADAS_POR_MES_EFECTIVO(10),
    VACACIONES_ADELANTADAS_POR_RECORD(11),
    VACACIONES_VENDIDAS(12),
    VACACIONES_PROGRAMADAS(13),
    VACACIONES_REPROGRAMADAS(14);

    private final int id;

    public int id() {
        return id;
    }
}
