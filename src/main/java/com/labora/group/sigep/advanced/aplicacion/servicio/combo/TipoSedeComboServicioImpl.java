package com.labora.group.sigep.advanced.aplicacion.servicio.combo;

import com.labora.group.sigep.advanced.aplicacion.casouso.combo.TipoSedeComboServicio;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import com.labora.group.sigep.advanced.dominio.modelo.TipoSede;
import com.labora.group.sigep.advanced.dominio.repositorio.TipoSedeRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class TipoSedeComboServicioImpl implements TipoSedeComboServicio {
    private final TipoSedeRepositorio repositorio;

    @Override
    public List<ComboDto> listarVigentes() {
        var vigente = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstado(vigente)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    private ComboDto enDto(TipoSede entidad) {
        return ComboDto.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getDescripcion())
                .build();
    }
}