package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoTipoRepositorio;
import com.labora.group.sigep.advanced.dominio.utilitarios.IntUtil;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.LegajoTipoRepositorioJpa;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LegajoTipoRepositorioImpl implements LegajoTipoRepositorio {
    private final LegajoTipoRepositorioJpa jpa;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public Optional<LegajoTipo> crear(LegajoTipo entidad) {
        entityManager.persist(entidad);
        entidad.setIdEstado(entidad.getEstado().getId());
        return Optional.of(entidad);
    }

    @Override
    public Optional<LegajoTipo> editar(LegajoTipo entidad) {
        if(IntUtil.esMenorOIgualACero(entidad.getId()))
            return Optional.empty();
        jpa.save(entidad);
        return jpa.findById(entidad.getId());
    }

    @Override
    public void eliminarPorId(Integer id) {
        jpa.deleteById(id);
    }

    @Override
    public Optional<LegajoTipo> buscarPorId(Integer id) {
        return jpa.findById(id);
    }

    @Override
    public List<LegajoTipo> listarPorIdEstado(Integer idEstado) {
        return jpa.findByIdEstado(idEstado);
    }

    @Override
    public List<LegajoTipo> listarSinIdEstado(Integer idEstado) {
        return jpa.findByIdEstadoNot(idEstado);
    }
}