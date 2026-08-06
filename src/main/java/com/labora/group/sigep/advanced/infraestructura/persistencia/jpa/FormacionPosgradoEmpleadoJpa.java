package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.FormacionPosgradoEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FormacionPosgradoEmpleadoJpa
        extends JpaRepository<FormacionPosgradoEmpleado, Integer> {
    @Query("" +
            " SELECT f" +
            " FROM FormacionPosgradoEmpleado f" +
            " JOIN FETCH f.empleado e" +
            " JOIN FETCH e.altas a" +
            " WHERE a.idEstado != 17 AND f.rutaSustento IS NOT NULL" +
            "  AND (f.migrado = false OR f.migrado IS NULL)")
    List<FormacionPosgradoEmpleado> findByNotMigrado();
}