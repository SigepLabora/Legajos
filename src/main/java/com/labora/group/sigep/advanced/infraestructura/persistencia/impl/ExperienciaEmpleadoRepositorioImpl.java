package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.ExperienciaEmpleado;
import com.labora.group.sigep.advanced.dominio.repositorio.ExperienciaEmpleadoRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.ExperienciaEmpleadoJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ExperienciaEmpleadoRepositorioImpl
        implements ExperienciaEmpleadoRepositorio {
    private final ExperienciaEmpleadoJpa jpa;

    @Override
    public List<ExperienciaEmpleado> listarNoMigrados() {
        return jpa.findByNotMigrado();
    }

    @Override
    @Transactional
    public boolean migradoPorId(Integer id) {
        var bd = jpa.findById(id);
        if(bd.isEmpty())
            return false;
        bd.get().setMigrado(true);
        return true;
    }
}