package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.tipo.mantenimiento.LegajoTipoMantenimientoDto;

import java.util.List;

public interface LegajoTipoMantenimientoServicio {
    List<LegajoTipoMantenimientoDto> listarVigentes();
}