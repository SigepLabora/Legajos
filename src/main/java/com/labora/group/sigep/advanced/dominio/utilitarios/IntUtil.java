package com.labora.group.sigep.advanced.dominio.utilitarios;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class IntUtil {
    public static boolean esMenorOIgualACero(Integer numero) {
        return !esMayorACero(numero);
    }

    public static boolean esMayorACero(Integer numero) {
        return Optional.ofNullable(numero).filter(x -> x > 0).isPresent();
    }

    public static int parsearOCero(Object objeto) {
        return Optional.ofNullable(objeto)
                .map(Object::toString)
                .filter(x -> x.matches("\\d+"))
                .map(Integer::parseInt)
                .orElse(0);
    }
}