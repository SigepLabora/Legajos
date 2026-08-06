package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.FormacionBasicaEmpleado;

import java.util.List;

public interface FormacionBasicaEmpleadoRepositorio {
    List<FormacionBasicaEmpleado> listarNoMigrados();

    boolean migradoPorId(Integer id);
}