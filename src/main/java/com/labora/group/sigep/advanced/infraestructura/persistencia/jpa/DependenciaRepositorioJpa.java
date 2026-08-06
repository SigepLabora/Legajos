package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Dependencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DependenciaRepositorioJpa
        extends JpaRepository<Dependencia, Integer> {
    List<Dependencia> findAllByIdEstado(Integer idEstado);

    @Query("" +
            " SELECT d" +
            " FROM DependenciaSede ds" +
            " JOIN ds.dependencia d" +
            " JOIN d.estado e" +
            " JOIN ds.sede.tipoSede ts" +
            " WHERE e.id = ?1 AND ts.id = ?2")
    List<Dependencia> findAllByIdEstadoAndIdTipoSede(Integer idEstado,
                                                     Integer idTipoSede);
}