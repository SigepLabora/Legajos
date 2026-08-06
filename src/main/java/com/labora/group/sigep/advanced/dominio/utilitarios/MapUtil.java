package com.labora.group.sigep.advanced.dominio.utilitarios;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class MapUtil {
    public static <T, U> boolean noTieneLlaveODatos(Map<T, U> map, String key) {
        if(map == null || key == null)
            return true;

        if(!map.containsKey(key))
            return true;

        return !Optional.ofNullable(map.get(key))
                .map(Object::toString)
                .filter(StringUtil::tieneDatosTrim)
                .isPresent();
    }
}
