package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.ExperienciaEmpleado;

import java.util.List;

public interface ExperienciaEmpleadoRepositorio {
    List<ExperienciaEmpleado> listarNoMigrados();

    boolean migradoPorId(Integer id);
}