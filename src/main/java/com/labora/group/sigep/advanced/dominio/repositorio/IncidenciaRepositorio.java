package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.constantes.ClaseIncidenciaEnum;
import com.labora.group.sigep.advanced.dominio.modelo.Incidencia;

import java.util.List;

public interface IncidenciaRepositorio {
    List<Incidencia> listarNoMigradosPorClase(ClaseIncidenciaEnum clase);

    boolean migradoPorId(Integer id);
}