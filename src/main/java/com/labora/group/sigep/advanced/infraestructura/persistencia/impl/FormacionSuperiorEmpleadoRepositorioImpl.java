package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.FormacionSuperiorEmpleado;
import com.labora.group.sigep.advanced.dominio.repositorio.FormacionSuperiorEmpleadoRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.FormacionSuperiorEmpleadoJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class FormacionSuperiorEmpleadoRepositorioImpl
        implements FormacionSuperiorEmpleadoRepositorio {
    private final FormacionSuperiorEmpleadoJpa jpa;

    @Override
    public List<FormacionSuperiorEmpleado> listarNoMigrados() {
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