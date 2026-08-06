package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoContenido;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;

import java.util.List;
import java.util.Optional;

public interface LegajoContenidoServicio {
    Optional<LegajoContenido> crear(LegajoContenido entidad);

    Optional<LegajoContenido> editar(LegajoContenido entidad);

    void eliminarPorId(Integer id);

    Optional<LegajoContenido> buscarPorId(Integer id);

    List<LegajoContenido> listarPorIdLegajoSeccion(int idLegajoSeccion);

    List<LegajoContenido> listarVigentesPorLegajoSeccion(int idLegajoSeccion);
}