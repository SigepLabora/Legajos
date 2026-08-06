package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.Legajo;

import java.util.List;
import java.util.Optional;

public interface LegajoRepositorio {
    Optional<Legajo> buscarPorId(int id);

    Legajo crear(Legajo legajo);

    Optional<Legajo> editar(Legajo legajo);

    boolean eliminarPorId(int id);

    List<Legajo> listarPorIdSeccionEIdAlta(
            Integer idLegajoSeccion, Integer idAlta);
}