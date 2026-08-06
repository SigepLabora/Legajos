package com.labora.group.sigep.advanced.aplicacion.servicio.combo;

import com.labora.group.sigep.advanced.aplicacion.casouso.combo.CondicionLaboralComboServicio;
import com.labora.group.sigep.advanced.dominio.constantes.Errores;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import com.labora.group.sigep.advanced.dominio.modelo.CondicionLaboral;
import com.labora.group.sigep.advanced.dominio.repositorio.CondicionLaboralRepositorio;
import com.labora.group.sigep.advanced.dominio.repositorio.RegimenLaboralRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class CondicionLaboralComboServicioImpl implements CondicionLaboralComboServicio {
    private final CondicionLaboralRepositorio repositorio;
    private final RegimenLaboralRepositorio regimenLaboralRepositorio;

    @Override
    public List<ComboDto> listarVigentes() {
        var vigente = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstado(vigente)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    @Override
    public List<ComboDto> listarVigentesPorRegimenLaboral(int idRegimenLaboral) {
        regimenLaboralRepositorio
                .buscarPorId(idRegimenLaboral)
                .orElseThrow(Errores.NO_EXISTE_REGIMEN_LABORAL::generar);

        var vigente = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstadoEIdRegimenLaboral(
                        vigente, idRegimenLaboral)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    private ComboDto enDto(CondicionLaboral entidad) {
        return ComboDto.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getDescripcion())
                .idPadre(entidad.getRegimenLaboral().getId())
                .build();
    }
}