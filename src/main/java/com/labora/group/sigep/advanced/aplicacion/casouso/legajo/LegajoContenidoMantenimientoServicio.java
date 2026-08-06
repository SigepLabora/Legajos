package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.contenido.mantenimiento.LegajoContenidoMantenimientoDto;

import java.util.List;

public interface LegajoContenidoMantenimientoServicio {
    List<LegajoContenidoMantenimientoDto> listarVigentesPorLegajoSeccion(int idLegajoSeccion);
}