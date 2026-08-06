package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.ConocimientoEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ConocimientoEmpleadoJpa
        extends JpaRepository<ConocimientoEmpleado, Integer> {
    @Query("" +
            " SELECT f" +
            " FROM ConocimientoEmpleado f" +
            " JOIN FETCH f.curso c" +
            " JOIN FETCH f.empleado e" +
            " JOIN FETCH e.altas a" +
            " WHERE a.idEstado != 17 AND f.rutaSustento IS NOT NULL" +
            "  AND (f.migrado = false OR f.migrado IS NULL)" +
            "  AND c.tipoConocimiento = ?1")
    List<ConocimientoEmpleado> findByNotMigrado(String tipoConocimiento);
}