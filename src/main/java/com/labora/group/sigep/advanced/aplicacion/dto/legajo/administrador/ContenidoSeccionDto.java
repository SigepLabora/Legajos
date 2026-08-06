package com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContenidoSeccionDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String descripcion;
    private String numeracion;
    private List<LegajoDto> legajos;
}