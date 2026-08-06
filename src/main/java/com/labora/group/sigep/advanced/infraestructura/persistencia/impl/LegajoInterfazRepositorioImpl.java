package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.Estado;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoInterfaz;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoInterfazRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.LegajoInterfazRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LegajoInterfazRepositorioImpl implements LegajoInterfazRepositorio {
    private final LegajoInterfazRepositorioJpa jpa;

    @Override
    public List<LegajoInterfaz> listarCompleto() {
        return jpa.findComplete();
    }

    @Override
    public Optional<LegajoInterfaz> guardar(LegajoInterfaz modelo) {
        return Optional.of(jpa.save(modelo));
    }

    @Override
    @Transactional
    public boolean editarInicioMigracion(int id, LocalDateTime fecha, Estado estado) {
        return jpa.startMigrationById(id, fecha, estado) > 0;
    }

    @Override
    @Transactional
    public boolean editarFinMigracion(int id, LocalDateTime fecha, Estado estado) {
        return jpa.finishMigrationById(id, fecha, estado) > 0;
    }

    @Override
    public Optional<LegajoInterfaz> buscarPorId(Integer id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<LegajoInterfaz> buscarPorIdCompleto(Integer id) {
        return jpa.findCompleteById(id);
    }

    @Override
    public Optional<LegajoInterfaz> buscarPorDescripcion(String tabla) {
        return jpa.findByDescripcion(tabla);
    }

    @Override
    public void eliminarPorId(Integer id) {
        jpa.deleteById(id);
    }
}