package com.labora.group.sigep.advanced.presentacion.dto.legajo.interfaz;

import com.labora.group.sigep.advanced.presentacion.dto.GenericoDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class LegajoInterfazRsDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String interfaz;
    private GenericoDto tipo;
    private GenericoDto seccion;
    private GenericoDto contenido;
    private String estadoMigracion;
    private String fechaInicioMigracion;
    private String fechaFinMigracion;
}