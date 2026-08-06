package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoCreacionRqDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoCreacionRsDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoEdicionDto;
import com.labora.group.sigep.advanced.dominio.modelo.Legajo;

import java.util.Optional;

public interface LegajoMantenimientoServicio {
    Optional<Legajo> buscarPorId(int id);

    Optional<LegajoCreacionRsDto> crear(LegajoCreacionRqDto legajo);

    Optional<LegajoEdicionDto> editar(Legajo legajo);

    boolean eliminarPorId(int id);
}