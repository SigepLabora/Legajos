package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoContenidoServicio;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoContenido;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoContenidoRepositorio;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoSeccionRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LegajoContenidoServicioImpl implements LegajoContenidoServicio {
    private final LegajoContenidoRepositorio repositorio;
    private final LegajoSeccionRepositorio legajoSeccionRepositorio;

    @Override
    public Optional<LegajoContenido> crear(LegajoContenido entidad) {
        return repositorio.crear(entidad);
    }

    @Override
    public Optional<LegajoContenido> editar(LegajoContenido entidad) {
        return repositorio.editar(entidad);
    }

    @Override
    @Transactional
    public void eliminarPorId(Integer id) {
        var bd = repositorio.buscarPorId(id).orElseThrow();
        bd.setEstado(EstadoEnum.ELIMINADO.entidad());
    }

    @Override
    public Optional<LegajoContenido> buscarPorId(Integer id) {
        return repositorio.buscarPorId(id);
    }

    @Override
    public List<LegajoContenido> listarPorIdLegajoSeccion(int idLegajoSeccion) {
        var e = EstadoEnum.ELIMINADO.id();
        return repositorio.listarSinIdEstadoPorIdLegajoSeccion(e, idLegajoSeccion);
    }

    @Override
    public List<LegajoContenido> listarVigentesPorLegajoSeccion(
            int idLegajoSeccion) {
        if(legajoSeccionRepositorio.buscarPorId(idLegajoSeccion).isEmpty())
            return List.of();

        var e = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorEstadoEIdLegajoSeccion(e, idLegajoSeccion);
    }
}