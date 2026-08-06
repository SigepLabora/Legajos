package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.AltaRenovacion;

import java.util.List;

public interface AltaRenovacionRepositorio {
    List<AltaRenovacion> listarNoMigrados();

    boolean migradoPorId(Integer id);
}