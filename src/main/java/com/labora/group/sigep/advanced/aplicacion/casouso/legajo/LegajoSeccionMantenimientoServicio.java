package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.seccion.mantenimiento.LegajoSeccionMantenimientoDto;

import java.util.List;

public interface LegajoSeccionMantenimientoServicio {
    List<LegajoSeccionMantenimientoDto> listarVigentesPorIdLegajoTipo(int idLegajoTipo);
}