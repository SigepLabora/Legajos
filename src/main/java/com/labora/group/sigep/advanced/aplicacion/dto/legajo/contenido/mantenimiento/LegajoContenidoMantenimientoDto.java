package com.labora.group.sigep.advanced.aplicacion.dto.legajo.contenido.mantenimiento;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.EstadoDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.seccion.mantenimiento.LegajoSeccionMantenimientoDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegajoContenidoMantenimientoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String numeracion;
    private String descripcion;
    private String abreviatura;
    private boolean porEntidad;
    private boolean obligatorio;
    private LegajoSeccionMantenimientoDto seccion;
    private EstadoDto estado;
}