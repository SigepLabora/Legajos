package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;

import java.util.List;
import java.util.Optional;

public interface LegajoSeccionRepositorio {
    Optional<LegajoSeccion> crear(LegajoSeccion entidad);

    Optional<LegajoSeccion> editar(LegajoSeccion entidad);

    void eliminarPorId(Integer id);

    Optional<LegajoSeccion> buscarPorId(Integer id);

    List<LegajoSeccion> listarPorIdEstadoEIdLegajoTipo(
            Integer idEstado, Integer idLegajoTipo);

    List<LegajoSeccion> listarSinIdEstadoPorIdLegajoTipo(
            Integer idEstado, Integer idLegajoTipo);
}