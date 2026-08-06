package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;

import java.util.List;
import java.util.Optional;

public interface LegajoTipoServicio {
    Optional<LegajoTipo> crear(LegajoTipo entidad);

    Optional<LegajoTipo> editar(LegajoTipo entidad);

    void eliminarPorId(Integer id);

    Optional<LegajoTipo> buscarPorId(Integer id);

    List<LegajoTipo> listar();

    List<LegajoTipo> listarVigentes();
}