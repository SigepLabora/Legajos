package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Legajo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LegajoRepositorioJpa extends JpaRepository<Legajo, Integer> {
    @Query("" +
            " SELECT l" +
            " FROM Legajo l" +
            " JOIN l.legajoContenido.legajoSeccion s" +
            " WHERE s.id = ?1 AND l.alta.id = ?2")
    List<Legajo> findByIdSeccionAndIdAlta(
            Integer idLegajoSeccion, Integer idAlta);
}