package com.labora.group.sigep.advanced.aplicacion.dto.legajo.seccion.mantenimiento;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.EstadoDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.tipo.mantenimiento.LegajoTipoMantenimientoDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegajoSeccionMantenimientoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer numeracion;
    private String descripcion;
    private String abreviatura;
    private String observaciones;
    private LegajoTipoMantenimientoDto tipo;
    private EstadoDto estado;
}