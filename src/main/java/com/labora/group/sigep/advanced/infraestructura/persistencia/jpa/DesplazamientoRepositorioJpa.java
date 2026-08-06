package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Desplazamiento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DesplazamientoRepositorioJpa
        extends JpaRepository<Desplazamiento, Integer> {
    @Query("" +
            " SELECT f" +
            " FROM Desplazamiento f" +
            " JOIN FETCH f.alta a" +
            " JOIN FETCH a.empleado e" +
            " WHERE a.idEstado != 17 AND f.rutaInformePersonal IS NOT NULL" +
            "  AND (f.migrado = false OR f.migrado IS NULL)")
    List<Desplazamiento> findByNotMigrado();
}