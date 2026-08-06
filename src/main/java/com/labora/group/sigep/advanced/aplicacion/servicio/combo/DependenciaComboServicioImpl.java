package com.labora.group.sigep.advanced.aplicacion.servicio.combo;

import com.labora.group.sigep.advanced.aplicacion.casouso.combo.DependenciaComboServicio;
import com.labora.group.sigep.advanced.dominio.constantes.Errores;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import com.labora.group.sigep.advanced.dominio.modelo.Dependencia;
import com.labora.group.sigep.advanced.dominio.repositorio.DependenciaRepositorio;
import com.labora.group.sigep.advanced.dominio.repositorio.TipoSedeRepositorio;
import com.labora.group.sigep.advanced.dominio.utilitarios.IntUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static java.util.stream.Collectors.toList;

@Service
@RequiredArgsConstructor
public class DependenciaComboServicioImpl implements DependenciaComboServicio {
    private final DependenciaRepositorio repositorio;
    private final TipoSedeRepositorio tipoSedeRepositorio;

    @Override
    public List<ComboDto> listarVigentes() {
        var vigente = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstado(vigente)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    @Override
    public List<ComboDto> listarVigentesPorTipoSede(int idTipoSede) {
        tipoSedeRepositorio.buscarPorId(idTipoSede)
                .orElseThrow(Errores.NO_EXISTE_TIPO_SEDE::generar);
        var vigente = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstadoeIdTipoSede(vigente, idTipoSede)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    private ComboDto enDto(Dependencia entidad) {
        return enDto(entidad, null);
    }

    private ComboDto enDto(Dependencia entidad, Integer idTipoSede) {
        ComboDto comboDto = ComboDto.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .build();

        if(IntUtil.esMayorACero(idTipoSede))
            comboDto.setIdPadre(idTipoSede);

        return comboDto;
    }
}