package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;

import java.util.List;
import java.util.Optional;

public interface LegajoSeccionServicio {
    Optional<LegajoSeccion> crear(LegajoSeccion entidad);

    Optional<LegajoSeccion> editar(LegajoSeccion entidad);

    void eliminarPorId(Integer id);

    Optional<LegajoSeccion> buscarPorId(Integer id);

    List<LegajoSeccion> listarPorIdLegajoTipo(int idLegajoTipo);

    List<LegajoSeccion> listarVigentesPorIdLegajoTipo(int idLegajoTipo);
}