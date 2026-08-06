package com.labora.group.sigep.advanced.aplicacion.dto.legajo.tipo.mantenimiento;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.EstadoDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegajoTipoMantenimientoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String descripcion;
    private String abreviatura;
    private EstadoDto estado;
}