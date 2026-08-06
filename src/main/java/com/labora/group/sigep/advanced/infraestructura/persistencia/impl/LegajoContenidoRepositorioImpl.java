package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoContenido;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoContenidoRepositorio;
import com.labora.group.sigep.advanced.dominio.utilitarios.IntUtil;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.LegajoContenidoRepositorioJpa;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LegajoContenidoRepositorioImpl implements LegajoContenidoRepositorio {
    private final LegajoContenidoRepositorioJpa jpa;
    private final EntityManager entityManager;

    @Override
    @Transactional
    public Optional<LegajoContenido> crear(LegajoContenido entidad) {
        entityManager.persist(entidad);
        entidad.setIdEstado(entidad.getEstado().getId());
        return Optional.of(entidad);
    }

    @Override
    public Optional<LegajoContenido> editar(LegajoContenido entidad) {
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
    public Optional<LegajoContenido> buscarPorId(Integer id) {
        return jpa.findById(id);
    }

    @Override
    public List<LegajoContenido> listarPorEstadoEIdLegajoSeccion(
            Integer idEstado, Integer idLegajoSeccion) {
        return jpa.findByIdEstadoAndIdLegajoSeccion(idEstado, idLegajoSeccion);
    }

    @Override
    public List<LegajoContenido> listarSinIdEstadoPorIdLegajoSeccion(
            Integer idEstado, Integer idLegajoSeccion) {
        return jpa.findByIdEstadoNotAndIdLegajoSeccion(idEstado, idLegajoSeccion);
    }
}