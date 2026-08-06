package com.labora.group.sigep.advanced.dominio.constantes;

import com.labora.group.sigep.advanced.dominio.utilitarios.StringUtil;
import lombok.RequiredArgsConstructor;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public enum TipoConocimientoEnum {
    ESPECIALIZADO("CONESPEC", "Conocimientos Especializados"),
    TECNICO("CONTEC", "Conocimientos Técnicos"),
    IDIOMA("IDIOMA", "Idioma"), OFIMATICA("OFIMATICA", "Ofimática");

    private static final Map<String, TipoConocimientoEnum> MAPA;
    private final String codigo;
    private final String descripcion;

    static {
        MAPA = new HashMap<>();
        for(var x : values())
            MAPA.put(x.codigo(), x);
    }

    public static TipoConocimientoEnum porCodigo(String codigo) {
        return Optional.ofNullable(codigo)
                .map(String::strip)
                .filter(StringUtil::tieneDatosSinEspacios)
                .filter(MAPA::containsKey)
                .map(MAPA::get)
                .orElse(null);
    }

    public String codigo() {
        return codigo;
    }
    
    public String descripcion() {
        return descripcion;
    }
}
