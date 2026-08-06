package com.labora.group.sigep.advanced.presentacion.dto.legajo.configuracion;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegajoContenidoRs implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String descripcion;
    private String abreviatura;
    private String numeracion;
    private String observaciones;
    private Boolean porEntidad;
    private Boolean obligatorio;
    private String estado;
}