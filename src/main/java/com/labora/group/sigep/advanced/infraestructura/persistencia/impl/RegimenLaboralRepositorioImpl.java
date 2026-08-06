package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.RegimenLaboral;
import com.labora.group.sigep.advanced.dominio.repositorio.RegimenLaboralRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.RegimenLaboralRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class RegimenLaboralRepositorioImpl implements RegimenLaboralRepositorio {
    private final RegimenLaboralRepositorioJpa jpa;

    @Override
    public Optional<RegimenLaboral> buscarPorId(Integer id) {
        return jpa.findById(id);
    }

    @Override
    public List<RegimenLaboral> listarPorIdEstado(Integer idEstado) {
        return jpa.findByIdEstado(idEstado);
    }
}