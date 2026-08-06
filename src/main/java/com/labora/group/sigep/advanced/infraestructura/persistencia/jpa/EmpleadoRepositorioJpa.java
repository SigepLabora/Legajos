package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface EmpleadoRepositorioJpa extends JpaRepository<Empleado, Integer> {
    @Query("" +
            " SELECT e" +
            " FROM Empleado e" +
            " JOIN FETCH e.estadoCivil" +
            " JOIN FETCH e.paisNacimiento" +
            " WHERE e.id = ?1")
    Optional<Empleado> findCompleteById(Integer id);
}