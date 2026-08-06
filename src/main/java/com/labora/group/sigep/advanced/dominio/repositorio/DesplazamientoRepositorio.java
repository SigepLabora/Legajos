package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.Desplazamiento;

import java.util.List;

public interface DesplazamientoRepositorio {
    List<Desplazamiento> listarNoMigrados();

    boolean migradoPorId(Integer id);
}