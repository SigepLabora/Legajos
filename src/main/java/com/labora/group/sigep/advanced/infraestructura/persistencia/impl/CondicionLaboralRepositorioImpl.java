package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.CondicionLaboral;
import com.labora.group.sigep.advanced.dominio.repositorio.CondicionLaboralRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.CondicionLaboralRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class CondicionLaboralRepositorioImpl
        implements CondicionLaboralRepositorio {
    private final CondicionLaboralRepositorioJpa jpa;

    @Override
    public List<CondicionLaboral> listarPorIdEstado(Integer idEstado) {
        return jpa.findAllByIdEstado(idEstado);
    }

    @Override
    public List<CondicionLaboral> listarPorIdEstadoEIdRegimenLaboral(
            int idEstado, int idRegimenLaboral) {
        return jpa.findAllByIdEstadoAndIdRegimenLaboral(idEstado,
                idRegimenLaboral);
    }
}
