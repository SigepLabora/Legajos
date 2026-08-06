package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoContenidoMantenimientoServicio;
import com.labora.group.sigep.advanced.dominio.constantes.Errores;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.EstadoDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.contenido.mantenimiento.LegajoContenidoMantenimientoDto;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoContenido;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoContenidoRepositorio;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoSeccionRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class LegajoContenidoMantenimientoServicioImpl implements LegajoContenidoMantenimientoServicio {
    private final LegajoContenidoRepositorio repositorio;
    private final LegajoSeccionRepositorio legajoSeccionRepositorio;

    @Override
    public List<LegajoContenidoMantenimientoDto> listarVigentesPorLegajoSeccion(int idLegajoSeccion) {
        if(legajoSeccionRepositorio.buscarPorId(idLegajoSeccion).isEmpty())
            return List.of();

        var idEstado = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorEstadoEIdLegajoSeccion(
                        idEstado, idLegajoSeccion)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    private LegajoContenidoMantenimientoDto enDto(LegajoContenido entidad) {
        return LegajoContenidoMantenimientoDto.builder()
                .id(entidad.getId())
                .numeracion(entidad.getNumeracion())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .porEntidad(entidad.getPorEntidad())
                .obligatorio(entidad.getObligatorio())
                .estado(EstadoEnum.buscarPorId(entidad.getEstado().getId()).dto())
                .build();
    }
}