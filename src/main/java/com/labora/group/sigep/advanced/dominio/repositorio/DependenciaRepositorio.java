package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.Dependencia;

import java.util.List;

public interface DependenciaRepositorio {
    List<Dependencia> listarPorIdEstado(Integer idEstado);

    List<Dependencia> listarPorIdEstadoeIdTipoSede(Integer idEstado,
                                                   Integer idTipoSede);
}