package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.LegajoTabla;

import java.util.List;
import java.util.Optional;

public interface LegajoTablaRepositorio {
    List<LegajoTabla> listarByIdEstado(Integer idEstado);

    Optional<LegajoTabla> buscarPorDescripcion(String descripcion);
}