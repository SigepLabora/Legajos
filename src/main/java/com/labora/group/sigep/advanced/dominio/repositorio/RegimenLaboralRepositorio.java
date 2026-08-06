package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.RegimenLaboral;

import java.util.List;
import java.util.Optional;

public interface RegimenLaboralRepositorio {
    Optional<RegimenLaboral> buscarPorId(Integer id);

    List<RegimenLaboral> listarPorIdEstado(Integer idEstado);
}