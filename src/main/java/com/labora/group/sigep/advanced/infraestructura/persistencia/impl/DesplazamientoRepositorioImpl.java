package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.Desplazamiento;
import com.labora.group.sigep.advanced.dominio.repositorio.DesplazamientoRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.DesplazamientoRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class DesplazamientoRepositorioImpl implements DesplazamientoRepositorio {
    private final DesplazamientoRepositorioJpa jpa;

    @Override
    public List<Desplazamiento> listarNoMigrados() {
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
