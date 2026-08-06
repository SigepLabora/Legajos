package com.labora.group.sigep.advanced.aplicacion.servicio.empleado;

import com.labora.group.sigep.advanced.aplicacion.casouso.empleado.EmpleadoServicio;
import com.labora.group.sigep.advanced.dominio.modelo.Empleado;
import com.labora.group.sigep.advanced.dominio.repositorio.EmpleadoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmpleadoServicioImpl implements EmpleadoServicio {
    private final EmpleadoRepositorio repositorio;

    @Override
    public Optional<Empleado> buscarPorId(Integer id) {
        return repositorio.buscarPorId(id);
    }

    @Override
    public Optional<Empleado> buscarPorIdAlta(Integer idAlta) {
        return repositorio.buscarPorIdAlta(idAlta);
    }
}