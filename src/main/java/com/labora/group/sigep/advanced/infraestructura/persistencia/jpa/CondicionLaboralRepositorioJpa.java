package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.CondicionLaboral;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CondicionLaboralRepositorioJpa
        extends JpaRepository<CondicionLaboral, Integer> {
    List<CondicionLaboral> findAllByIdEstado(Integer idEstado);
    List<CondicionLaboral> findAllByIdEstadoAndIdRegimenLaboral(
            Integer idEstado, Integer idRegimenLaboral);
}