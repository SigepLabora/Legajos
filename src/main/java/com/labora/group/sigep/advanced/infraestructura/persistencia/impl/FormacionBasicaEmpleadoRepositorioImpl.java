package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.FormacionBasicaEmpleado;
import com.labora.group.sigep.advanced.dominio.repositorio.FormacionBasicaEmpleadoRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.FormacionBasicaEmpleadoJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class FormacionBasicaEmpleadoRepositorioImpl
        implements FormacionBasicaEmpleadoRepositorio {
    private final FormacionBasicaEmpleadoJpa jpa;

    @Override
    public List<FormacionBasicaEmpleado> listarNoMigrados() {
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