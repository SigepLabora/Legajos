package com.labora.group.sigep.advanced.aplicacion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RespuestaDto<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private boolean ok;
    private String mensaje;
    private T datos;

    public boolean tieneErrores() {
        return !ok;
    }

    public static <T> RespuestaDto ok() {
        return RespuestaDto.<T>builder().ok(true).build();
    }

    public static <T> RespuestaDto error(T datos) {
        return RespuestaDto.<T>builder().ok(false).datos(datos).build();
    }
}
