package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.constantes.TipoConocimientoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.ConocimientoEmpleado;
import com.labora.group.sigep.advanced.dominio.repositorio.ConocimientoEmpleadoRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.ConocimientoEmpleadoJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ConocimientoEmpleadoRepositorioImpl
        implements ConocimientoEmpleadoRepositorio {
    private final ConocimientoEmpleadoJpa jpa;

    @Override
    public List<ConocimientoEmpleado> listarNoMigradosPorTipo(TipoConocimientoEnum e) {
        return jpa.findByNotMigrado(e.codigo());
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