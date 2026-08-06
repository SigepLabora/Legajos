package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LegajoSeccionRepositorioJpa
        extends JpaRepository<LegajoSeccion, Integer> {
    List<LegajoSeccion> findByIdEstadoAndIdLegajoTipo(
            Integer idEstado, Integer idLegajoTipo);

    List<LegajoSeccion> findByIdEstadoNotAndIdLegajoTipo(
            Integer idEstado, Integer idLegajoTipo);
}