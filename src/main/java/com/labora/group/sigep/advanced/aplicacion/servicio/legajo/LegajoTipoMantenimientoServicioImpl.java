package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoTipoMantenimientoServicio;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.EstadoDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.tipo.mantenimiento.LegajoTipoMantenimientoDto;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoTipoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LegajoTipoMantenimientoServicioImpl implements LegajoTipoMantenimientoServicio {
    private final LegajoTipoRepositorio repositorio;

    @Override
    public List<LegajoTipoMantenimientoDto> listarVigentes() {
        var idEstado = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstado(idEstado)
                .stream()
                .map(this::enDto)
                .toList();
    }

    private LegajoTipoMantenimientoDto enDto(LegajoTipo entidad) {
        final var idEstado = entidad.getEstado().getId();
        return LegajoTipoMantenimientoDto.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .estado(EstadoEnum.buscarPorId(idEstado).dto())
                .build();
    }
}