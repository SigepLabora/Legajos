package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoSeccionMantenimientoServicio;
import com.labora.group.sigep.advanced.dominio.constantes.Errores;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.EstadoDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.seccion.mantenimiento.LegajoSeccionMantenimientoDto;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoSeccionRepositorio;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoTipoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class LegajoSeccionMantenimientoServicioImpl implements LegajoSeccionMantenimientoServicio {
    private final LegajoSeccionRepositorio repositorio;
    private final LegajoTipoRepositorio legajoTipoRepositorio;

    @Override
    public List<LegajoSeccionMantenimientoDto> listarVigentesPorIdLegajoTipo(int idLegajoTipo) {
        legajoTipoRepositorio.buscarPorId(idLegajoTipo)
                .orElseThrow(Errores.NO_EXISTE_LEGAJO_TIPO::generar);
        var idEstado = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstadoEIdLegajoTipo(idEstado, idLegajoTipo)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    private LegajoSeccionMantenimientoDto enDto(LegajoSeccion entidad) {
        return LegajoSeccionMantenimientoDto.builder()
                .id(entidad.getId())
                .numeracion(entidad.getNumeracion())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .observaciones(entidad.getObservaciones())
                .estado(EstadoEnum.buscarPorId(entidad.getEstado().getId()).dto())
                .build();
    }
}