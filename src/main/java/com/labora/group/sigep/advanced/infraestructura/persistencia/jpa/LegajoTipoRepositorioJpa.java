package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LegajoTipoRepositorioJpa
        extends JpaRepository<LegajoTipo, Integer> {
    List<LegajoTipo> findByIdEstado(Integer idEstado);

    List<LegajoTipo> findByIdEstadoNot(Integer idEstado);
}