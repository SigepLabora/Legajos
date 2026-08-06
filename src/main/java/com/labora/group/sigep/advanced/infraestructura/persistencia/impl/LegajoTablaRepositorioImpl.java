package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoTabla;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoTablaRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.LegajoTablaRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class LegajoTablaRepositorioImpl implements LegajoTablaRepositorio {
    private final LegajoTablaRepositorioJpa jpa;

    @Override
    public List<LegajoTabla> listarByIdEstado(Integer idEstado) {
        return jpa.findByIdEstado(idEstado);
    }

    @Override
    public Optional<LegajoTabla> buscarPorDescripcion(String descripcion) {
        return jpa.findByDescripcion(descripcion);
    }
}