package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Alta;
import com.labora.group.sigep.advanced.dominio.modelo.FormacionBasicaEmpleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FormacionBasicaEmpleadoJpa
        extends JpaRepository<FormacionBasicaEmpleado, Integer> {
    @Query("" +
            " SELECT f" +
            " FROM FormacionBasicaEmpleado f" +
            " JOIN FETCH f.empleado e" +
            " JOIN FETCH e.altas a" +
            " WHERE a.idEstado != 17 AND f.rutaSustento IS NOT NULL" +
            "  AND (f.migrado = false OR f.migrado IS NULL)")
    List<FormacionBasicaEmpleado> findByNotMigrado();
}