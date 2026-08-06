package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.RegimenLaboral;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegimenLaboralRepositorioJpa
        extends JpaRepository<RegimenLaboral, Integer> {
    List<RegimenLaboral> findByIdEstado(Integer idEstado);
}