package com.labora.group.sigep.advanced.aplicacion.casouso.legajo;

import com.labora.group.sigep.advanced.dominio.modelo.Estado;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTabla;

import java.util.List;
import java.util.Optional;

public interface LegajoTablaServicio {
    List<LegajoTabla> listarVigentes();

    Optional<LegajoTabla> buscarPorDescripcion(String descripcion);
}