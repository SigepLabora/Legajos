package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.TipoSede;
import com.labora.group.sigep.advanced.dominio.repositorio.TipoSedeRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.TipoSedeRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class TipoSedeRepositorioImpl implements TipoSedeRepositorio {
    private final TipoSedeRepositorioJpa jpa;

    @Override
    public Optional<TipoSede> buscarPorId(Integer id) {
        return jpa.findById(id);
    }

    @Override
    public List<TipoSede> listarPorIdEstado(Integer idEstado) {
        return jpa.findByIdEstado(idEstado);
    }
}