package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.AltaRenovacion;
import com.labora.group.sigep.advanced.dominio.repositorio.AltaRenovacionRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.AltaRenovacionRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class AltaRenovacionRepositorioImpl implements AltaRenovacionRepositorio {
    private final AltaRenovacionRepositorioJpa jpa;

    @Override
    public List<AltaRenovacion> listarNoMigrados() {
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
