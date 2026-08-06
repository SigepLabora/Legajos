package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.FormacionPosgradoEmpleado;

import java.util.List;

public interface FormacionPosgradoEmpleadoRepositorio {
    List<FormacionPosgradoEmpleado> listarNoMigrados();

    boolean migradoPorId(Integer id);
}