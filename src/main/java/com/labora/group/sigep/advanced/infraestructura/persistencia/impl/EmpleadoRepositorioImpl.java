package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.Alta;
import com.labora.group.sigep.advanced.dominio.modelo.Empleado;
import com.labora.group.sigep.advanced.dominio.repositorio.EmpleadoRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.AltaRepositorioJpa;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.EmpleadoRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EmpleadoRepositorioImpl implements EmpleadoRepositorio {
    private final EmpleadoRepositorioJpa jpa;
    private final AltaRepositorioJpa altaJpa;

    @Override
    public Optional<Empleado> buscarPorId(Integer id) {
        return jpa.findById(id);
    }

    @Override
    public Optional<Empleado> buscarCompletoPorId(Integer id) {
        return jpa.findCompleteById(id);
    }

    @Override
    public Optional<Empleado> buscarPorIdAlta(Integer idAlta) {
        return altaJpa.findWithEmpleadoById(idAlta)
                .map(Alta::getEmpleado);
    }
}