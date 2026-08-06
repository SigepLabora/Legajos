package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.Dependencia;
import com.labora.group.sigep.advanced.dominio.repositorio.DependenciaRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.DependenciaRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DependenciaRepositorioImpl implements DependenciaRepositorio {
    private final DependenciaRepositorioJpa jpa;

    @Override
    public List<Dependencia> listarPorIdEstado(Integer idEstado) {
        return jpa.findAllByIdEstado(idEstado);
    }

    @Override
    public List<Dependencia> listarPorIdEstadoeIdTipoSede(Integer idEstado,
                                                          Integer idTipoSede) {
        return jpa.findAllByIdEstadoAndIdTipoSede(idEstado, idTipoSede);
    }
}
