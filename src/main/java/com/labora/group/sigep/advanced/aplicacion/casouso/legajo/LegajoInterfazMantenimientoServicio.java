package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoInterfaz;

import java.util.List;
import java.util.Optional;

public interface LegajoInterfazMantenimientoServicio {
    List<LegajoInterfaz> listar();

    Optional<LegajoInterfaz> guardar(LegajoInterfaz modelo);

    Optional<LegajoInterfaz> buscarPorId(Integer id);

    Optional<LegajoInterfaz> buscarPorDescripcion(String descripcion);

    void eliminarPorId(Integer id);
}