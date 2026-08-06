package com.labora.group.sigep.advanced.dominio.constantes;

import lombok.RequiredArgsConstructor;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RequiredArgsConstructor
public enum LegajoTablaEnum {
    FORMACION_BASICA(1, "Formación Básica"),
    FORMACION_SUPERIOR(2, "Formación Superior"),
    FORMACION_POSGRADO(3, "Formación Posgrado"),
    CONOCIMIENTOS_ESPECIALIZADOS(4, "Conocimientos Especializados"),
    CONOCIMIENTOS_TECNICOS(5, "Conocimientos Técnicos"),
    CONOCIMIENTOS_OTROS(6, "Conocimientos Otros"),
    EXPERIENCIA_LABORAL(7, "Experiencia Laboral"),
    ALTAS(8, "Altas"),
    RENOVACIONES(9, "Renovaciones"),
    BAJAS(10, "Bajas"),
    DESPLAZAMIENTOS(11, "Desplazamientos"),
    VACACIONES(12, "Vacaciones"),
    LICENCIAS(13, "Licencias"),
    DESCANSOS_MEDICOS(14, "Descansos Médicos");

    private static final Map<Integer, LegajoTablaEnum> MAPA;
    private final Integer id;
    private final String descripcion;

    static {
        MAPA = Stream.of(values())
                .collect(Collectors.toMap(x -> x.id(), Function.identity()));
    }

    public static LegajoTablaEnum porId(Integer id) {
        return Optional.ofNullable(id)
                .filter(MAPA::containsKey)
                .map(MAPA::get)
                .orElseThrow();
    }

    public Integer id() {
        return this.id;
    }
}