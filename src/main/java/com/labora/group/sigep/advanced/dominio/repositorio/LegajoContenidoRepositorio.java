package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoContenido;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;

import java.util.List;
import java.util.Optional;

public interface LegajoContenidoRepositorio {
    Optional<LegajoContenido> crear(LegajoContenido entidad);

    Optional<LegajoContenido> editar(LegajoContenido entidad);

    void eliminarPorId(Integer id);

    Optional<LegajoContenido> buscarPorId(Integer id);

    List<LegajoContenido> listarPorEstadoEIdLegajoSeccion(
            Integer idEstado, Integer idLegajoSeccion);

    List<LegajoContenido> listarSinIdEstadoPorIdLegajoSeccion(
            Integer idEstado, Integer idLegajoSeccion);
}