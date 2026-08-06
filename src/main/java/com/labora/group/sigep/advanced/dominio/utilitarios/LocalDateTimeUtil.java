package com.labora.group.sigep.advanced.dominio.utilitarios;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class LocalDateTimeUtil {
    public static String enCadena(LocalDateTime fecha) {
        if(fecha == null)
            return null;
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss"));
    }
}