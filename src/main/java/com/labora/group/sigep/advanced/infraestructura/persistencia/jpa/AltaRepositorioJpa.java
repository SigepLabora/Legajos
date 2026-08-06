package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Alta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AltaRepositorioJpa extends JpaRepository<Alta, Integer> {
    @Query(" SELECT a" +
            " FROM Alta a" +
            " JOIN FETCH a.dependencia d" +
            " JOIN FETCH a.regimenLaboral" +
            " JOIN FETCH a.condicionLaboral" +
            " JOIN FETCH a.tipoIngreso" +
            " JOIN FETCH a.cargo" +
            " WHERE a.empleado.id = ?1")
    List<Alta> findByIdEmpleadoOrderLatest(Integer id);

    @Query("SELECT a FROM Alta a JOIN FETCH a.empleado e WHERE a.id = ?1")
    Optional<Alta> findWithEmpleadoById(Integer idAlta);

    @Query("" +
            " SELECT a" +
            " FROM Alta a" +
            " JOIN FETCH a.empleado e" +
            " WHERE a.idEstado != 17 AND a.rutaContrato IS NOT NULL" +
            "  AND (a.migrado = false OR a.migrado IS NULL)")
    List<Alta> findByContratoNotMigrado();

    @Query("" +
            " SELECT a" +
            " FROM Alta a" +
            " JOIN FETCH a.empleado e" +
            " WHERE a.idEstado != 17 AND a.rutaDocumentoBaja IS NOT NULL" +
            "  AND (a.migradoBaja = false OR a.migradoBaja IS NULL)")
    List<Alta> findByBajaNotMigrada();
}