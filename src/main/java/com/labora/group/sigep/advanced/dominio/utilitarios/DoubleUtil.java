package com.labora.group.sigep.advanced.dominio.utilitarios;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class DoubleUtil {
    public static double convertirEnDosDecimales(Object object) {
        return Double.parseDouble(StringUtil.convertirEnDosDecimales(object));
    }
}