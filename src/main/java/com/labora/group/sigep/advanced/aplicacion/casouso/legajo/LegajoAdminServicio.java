package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.ContenidoSeccionDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.DatosPersonalesDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.LegajoAdminRqDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.LegajoAdminRsDto;

import java.util.List;
import java.util.Optional;

public interface LegajoAdminServicio {
    int contar(LegajoAdminRqDto rq);

    List<LegajoAdminRsDto> listar(LegajoAdminRqDto rq);

    Optional<DatosPersonalesDto> obtenerDatosPersonalesPorIdEmpleado(int idEmpleado);

    List<ContenidoSeccionDto> obtenerContenidoYLegajosPorIdSeccionEIdAlta(int idSeccion, int idAlta);
}