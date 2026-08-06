package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoContenido;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LegajoContenidoRepositorioJpa
        extends JpaRepository<LegajoContenido, Integer> {
    List<LegajoContenido> findByIdEstadoAndIdLegajoSeccion(
            Integer idEstado, Integer idLegajoSeccion);

    List<LegajoContenido> findByIdEstadoNotAndIdLegajoSeccion(
            Integer idEstado, Integer idLegajoSeccion);
}