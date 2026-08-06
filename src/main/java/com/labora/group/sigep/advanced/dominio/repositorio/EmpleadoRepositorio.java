package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.Empleado;

import java.util.Optional;

public interface EmpleadoRepositorio {
    Optional<Empleado> buscarPorId(Integer id);

    Optional<Empleado> buscarCompletoPorId(Integer id);

    Optional<Empleado> buscarPorIdAlta(Integer idAlta);
}