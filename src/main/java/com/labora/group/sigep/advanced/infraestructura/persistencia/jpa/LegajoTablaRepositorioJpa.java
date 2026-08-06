package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoTabla;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface LegajoTablaRepositorioJpa
        extends JpaRepository<LegajoTabla, Integer> {
    List<LegajoTabla> findByIdEstado(Integer idEstado);

    Optional<LegajoTabla> findByDescripcion(String descripcion);
}