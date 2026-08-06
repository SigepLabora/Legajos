package com.labora.group.sigep.advanced.aplicacion.casouso.empleado;

import com.labora.group.sigep.advanced.dominio.modelo.Empleado;

import java.util.Optional;

public interface EmpleadoServicio {
    Optional<Empleado> buscarPorId(Integer id);

    Optional<Empleado> buscarPorIdAlta(Integer idAlta);
}