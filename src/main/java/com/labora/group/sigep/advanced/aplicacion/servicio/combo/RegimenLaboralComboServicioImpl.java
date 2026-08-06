package com.labora.group.sigep.advanced.aplicacion.servicio.combo;

import com.labora.group.sigep.advanced.aplicacion.casouso.combo.RegimenLaboralComboServicio;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import com.labora.group.sigep.advanced.dominio.modelo.RegimenLaboral;
import com.labora.group.sigep.advanced.dominio.repositorio.RegimenLaboralRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class RegimenLaboralComboServicioImpl implements RegimenLaboralComboServicio {
    private final RegimenLaboralRepositorio repositorio;

    @Override
    public List<ComboDto> listarVigentes() {
        var vigente = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstado(vigente)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    private ComboDto enDto(RegimenLaboral entidad) {
        return ComboDto.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .build();
    }
}