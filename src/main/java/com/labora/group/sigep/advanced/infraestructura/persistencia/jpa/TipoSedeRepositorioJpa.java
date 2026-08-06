package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.TipoSede;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TipoSedeRepositorioJpa
        extends JpaRepository<TipoSede, Integer> {
    List<TipoSede> findByIdEstado(Integer idEstado);
}