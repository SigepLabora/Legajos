package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Estado;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoInterfaz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface LegajoInterfazRepositorioJpa
        extends JpaRepository<LegajoInterfaz, Integer> {
    @Query("" +
            " SELECT l" +
            " FROM LegajoInterfaz l" +
            " JOIN FETCH l.legajoTabla t" +
            " JOIN FETCH l.legajoContenido c" +
            " JOIN FETCH c.legajoSeccion s" +
            " JOIN FETCH s.legajoTipo" +
            " JOIN FETCH s.estado")
    List<LegajoInterfaz> findComplete();

    @Query("" +
            " SELECT l" +
            " FROM LegajoInterfaz l" +
            " JOIN FETCH l.legajoTabla t" +
            " JOIN FETCH l.legajoContenido c" +
            " JOIN FETCH c.legajoSeccion s" +
            " JOIN FETCH s.legajoTipo" +
            " JOIN FETCH s.estado" +
            " WHERE l.idLegajoContenido = ?1")
    Optional<LegajoInterfaz> findCompleteById(Integer id);

    @Query("" +
            " SELECT l" +
            " FROM LegajoInterfaz l" +
            " JOIN FETCH l.legajoTabla t" +
            " WHERE t.descripcion = ?1")
    Optional<LegajoInterfaz> findByDescripcion(String descripcion);

    @Modifying
    @Query("" +
            " UPDATE LegajoInterfaz l SET" +
            "  l.fechaInicioMigracion = ?2, l.estadoMigracion = ?3" +
            " WHERE l.id = ?1")
    int startMigrationById(Integer id, LocalDateTime fecha, Estado estado);

    @Modifying
    @Query("" +
            " UPDATE LegajoInterfaz l SET" +
            "  l.fechaFinMigracion = ?2, l.estadoMigracion = ?3" +
            " WHERE l.id = ?1")
    int finishMigrationById(Integer id, LocalDateTime fecha, Estado estado);
}