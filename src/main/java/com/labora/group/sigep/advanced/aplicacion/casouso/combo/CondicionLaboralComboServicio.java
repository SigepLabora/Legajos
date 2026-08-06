package com.labora.group.sigep.advanced.aplicacion.casouso.combo;

import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;

import java.util.List;

public interface CondicionLaboralComboServicio {
    List<ComboDto> listarVigentes();

    List<ComboDto> listarVigentesPorRegimenLaboral(int idRegimenLaboral);
}