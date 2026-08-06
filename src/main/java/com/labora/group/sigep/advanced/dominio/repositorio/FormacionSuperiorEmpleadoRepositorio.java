package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.FormacionSuperiorEmpleado;

import java.util.List;

public interface FormacionSuperiorEmpleadoRepositorio {
    List<FormacionSuperiorEmpleado> listarNoMigrados();

    boolean migradoPorId(Integer id);
}