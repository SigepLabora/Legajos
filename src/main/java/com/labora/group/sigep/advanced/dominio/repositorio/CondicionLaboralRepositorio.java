package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.CondicionLaboral;

import java.util.List;

public interface CondicionLaboralRepositorio {
    List<CondicionLaboral> listarPorIdEstado(Integer idEstado);

    List<CondicionLaboral> listarPorIdEstadoEIdRegimenLaboral(
            int idEstado, int idRegimenLaboral);
}