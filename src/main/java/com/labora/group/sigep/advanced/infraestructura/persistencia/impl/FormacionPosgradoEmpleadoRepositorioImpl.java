package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.FormacionPosgradoEmpleado;
import com.labora.group.sigep.advanced.dominio.repositorio.FormacionPosgradoEmpleadoRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.FormacionPosgradoEmpleadoJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class FormacionPosgradoEmpleadoRepositorioImpl
        implements FormacionPosgradoEmpleadoRepositorio {
    private final FormacionPosgradoEmpleadoJpa jpa;

    @Override
    public List<FormacionPosgradoEmpleado> listarNoMigrados() {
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