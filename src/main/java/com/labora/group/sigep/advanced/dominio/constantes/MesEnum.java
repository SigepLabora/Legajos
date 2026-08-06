package com.labora.group.sigep.advanced.dominio.constantes;

import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RequiredArgsConstructor
public enum MesEnum {
    ENERO(1, "Enero"),
    FEBRERO(2, "Febrero"),
    MARZO(3, "Marzo"),
    ABRIL(4, "Abril"),
    MAYO(5, "Mayo"),
    JUNIO(6, "Junio"),
    JULIO(7, "Julio"),
    AGOSTO(8, "Agosto"),
    SEPTIEMBRE(9, "Septiembre"),
    OCTUBRE(10, "Octubre"),
    NOVIEMBRE(11, "Noviembre"),
    DICIEMBRE(12, "Diciembre");

    private final int id;
    private final String descripcion;
    private static final List<ComboDto> DATA = Stream.of(values()).map(x -> new ComboDto(x.id, x.descripcion)).collect(Collectors.toList());

    public static List<ComboDto> lista() {
        return DATA;
    }
}