package com.labora.group.sigep.advanced.aplicacion.casouso.combo;

import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;

import java.util.List;

public interface DependenciaComboServicio {
    List<ComboDto> listarVigentes();

    List<ComboDto> listarVigentesPorTipoSede(int idTipoSede);
}