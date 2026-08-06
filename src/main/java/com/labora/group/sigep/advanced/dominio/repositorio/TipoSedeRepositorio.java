package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.TipoSede;

import java.util.List;
import java.util.Optional;

public interface TipoSedeRepositorio {
    Optional<TipoSede> buscarPorId(Integer id);

    List<TipoSede> listarPorIdEstado(Integer idEstado);
}