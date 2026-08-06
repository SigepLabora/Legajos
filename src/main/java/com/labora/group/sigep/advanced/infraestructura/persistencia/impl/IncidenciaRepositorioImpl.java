package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.constantes.ClaseIncidenciaEnum;
import com.labora.group.sigep.advanced.dominio.modelo.Incidencia;
import com.labora.group.sigep.advanced.dominio.repositorio.IncidenciaRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.IncidenciaRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class IncidenciaRepositorioImpl implements IncidenciaRepositorio {
    private final IncidenciaRepositorioJpa jpa;

    @Override
    public List<Incidencia> listarNoMigradosPorClase(ClaseIncidenciaEnum clase) {
        return jpa.findByNotMigradoByIdClaseIncidencia(clase.id());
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
