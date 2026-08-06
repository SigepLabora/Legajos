package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoSeccionRepositorio;
import com.labora.group.sigep.advanced.dominio.utilitarios.IntUtil;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.LegajoSeccionRepositorioJpa;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LegajoSeccionRepositorioImpl implements LegajoSeccionRepositorio {
    private final LegajoSeccionRepositorioJpa jpa;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public Optional<LegajoSeccion> crear(LegajoSeccion entidad) {
        entityManager.persist(entidad);
        entidad.setIdEstado(entidad.getEstado().getId());
        return Optional.of(entidad);
    }

    @Override
    public Optional<LegajoSeccion> editar(LegajoSeccion entidad) {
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
    public Optional<LegajoSeccion> buscarPorId(Integer id) {
        return jpa.findById(id);
    }

    @Override
    public List<LegajoSeccion> listarPorIdEstadoEIdLegajoTipo(
            Integer idEstado, Integer idLegajoTipo) {
        return jpa.findByIdEstadoAndIdLegajoTipo(idEstado, idLegajoTipo);
    }

    @Override
    public List<LegajoSeccion> listarSinIdEstadoPorIdLegajoTipo(
            Integer idEstado, Integer idLegajoTipo) {
        return jpa.findByIdEstadoNotAndIdLegajoTipo(idEstado, idLegajoTipo);
    }
}