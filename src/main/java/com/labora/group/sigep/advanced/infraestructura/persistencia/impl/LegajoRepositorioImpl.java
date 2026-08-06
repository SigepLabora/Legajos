package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.Legajo;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.LegajoRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LegajoRepositorioImpl implements LegajoRepositorio {
    private final LegajoRepositorioJpa jpa;

    @Override
    public Optional<Legajo> buscarPorId(int id) {
        return jpa.findById(id);
    }

    @Override
    public Legajo crear(Legajo legajo) {
        return jpa.save(legajo);
    }

    @Override
    public Optional<Legajo> editar(Legajo legajo) {
        if(legajo.getId() == null)
            return Optional.empty();
        return Optional.ofNullable(jpa.save(legajo));
    }

    @Override
    public boolean eliminarPorId(int id) {
        jpa.deleteById(id);
        return true;
    }

    @Override
    public List<Legajo> listarPorIdSeccionEIdAlta(
            Integer idLegajoSeccion, Integer idAlta) {
        return jpa.findByIdSeccionAndIdAlta(idLegajoSeccion, idAlta);
    }
}