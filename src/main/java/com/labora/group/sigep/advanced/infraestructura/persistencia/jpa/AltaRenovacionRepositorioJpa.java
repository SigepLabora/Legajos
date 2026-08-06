package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.AltaRenovacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AltaRenovacionRepositorioJpa
        extends JpaRepository<AltaRenovacion, Integer> {
    @Query("" +
            " SELECT f" +
            " FROM AltaRenovacion f" +
            " JOIN FETCH f.alta a" +
            " JOIN FETCH a.empleado e" +
            " WHERE a.idEstado != 17 AND f.rutaSustento IS NOT NULL" +
            "  AND (f.migrado = false OR f.migrado IS NULL)")
    List<AltaRenovacion> findByNotMigrado();
}