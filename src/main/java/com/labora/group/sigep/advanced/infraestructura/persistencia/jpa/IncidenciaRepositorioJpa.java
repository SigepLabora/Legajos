package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Incidencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IncidenciaRepositorioJpa
        extends JpaRepository<Incidencia, Integer> {
    @Query("" +
            " SELECT f" +
            " FROM Incidencia f" +
            " JOIN FETCH f.alta a" +
            " JOIN FETCH a.empleado e" +
            " WHERE a.idEstado != 17 AND f.rutaSustentoRecepcion IS NOT NULL" +
            "  AND f.tipoIncidencia.claseIncidencia.id = ?1 " +
            "  AND (f.migrado = false OR f.migrado IS NULL)")
    List<Incidencia> findByNotMigradoByIdClaseIncidencia(Integer id);
}