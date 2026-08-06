package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;

import java.util.List;
import java.util.Optional;

public interface LegajoTipoRepositorio {
    Optional<LegajoTipo> crear(LegajoTipo entidad);

    Optional<LegajoTipo> editar(LegajoTipo entidad);

    void eliminarPorId(Integer id);

    Optional<LegajoTipo> buscarPorId(Integer id);

    List<LegajoTipo> listarPorIdEstado(Integer idEstado);

    List<LegajoTipo> listarSinIdEstado(Integer idEstado);
}