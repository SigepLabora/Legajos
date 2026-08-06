package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.Estado;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoInterfaz;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface LegajoInterfazRepositorio {
    List<LegajoInterfaz> listarCompleto();

    Optional<LegajoInterfaz> guardar(LegajoInterfaz modelo);

    boolean editarInicioMigracion(int id, LocalDateTime fecha, Estado estado);

    boolean editarFinMigracion(int id, LocalDateTime fecha, Estado estado);

    Optional<LegajoInterfaz> buscarPorId(Integer id);

    Optional<LegajoInterfaz> buscarPorIdCompleto(Integer id);

    Optional<LegajoInterfaz> buscarPorDescripcion(String descripcion);

    void eliminarPorId(Integer id);
}