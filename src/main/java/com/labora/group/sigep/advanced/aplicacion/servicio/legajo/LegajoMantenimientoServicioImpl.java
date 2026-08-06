package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoMantenimientoServicio;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoCreacionRqDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoCreacionRsDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoEdicionDto;
import com.labora.group.sigep.advanced.aplicacion.mapeo.LegajoMantenimientoMapeo;
import com.labora.group.sigep.advanced.dominio.modelo.Legajo;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LegajoMantenimientoServicioImpl implements LegajoMantenimientoServicio {
    private final LegajoRepositorio repositorio;
    private final LegajoMantenimientoMapeo mapeo;

    @Override
    public Optional<Legajo> buscarPorId(int id) {
        return repositorio.buscarPorId(id);
    }

    @Override
    public Optional<LegajoCreacionRsDto> crear(LegajoCreacionRqDto legajo) {
        return Optional.ofNullable(legajo)
                .map(mapeo::enEntidad)
                .map(repositorio::crear)
                .map(entidad -> LegajoCreacionRsDto.builder()
                        .id(entidad.getId())
                        .idContenido(legajo.getIdContenido())
                        .idAlta(legajo.getIdAlta())
                        .idTipoDocumento(legajo.getIdTipoDocumento())
                        .idEstado(legajo.getIdEstado())
                        .descripcion(legajo.getDescripcion())
                        .rutaArchivo(legajo.getRutaArchivo())
                        .fechaArchivo(legajo.getFechaArchivo())
                        .build());
    }

    @Override
    public Optional<LegajoEdicionDto> editar(Legajo legajo) {
        return Optional.ofNullable(legajo)
                .flatMap(repositorio::editar)
                .map(x -> LegajoEdicionDto.builder()
                        .idTipoDocumento(x.getIdLegajoTipoDocumento())
                        .descripcion(x.getNombreArchivo())
                        .build());
    }

    @Override
    public boolean eliminarPorId(int id) {
        return repositorio.eliminarPorId(id);
    }
}