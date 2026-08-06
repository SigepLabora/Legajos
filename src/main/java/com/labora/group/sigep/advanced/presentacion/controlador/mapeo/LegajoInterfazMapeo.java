package com.labora.group.sigep.advanced.presentacion.controlador.mapeo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoTablaServicio;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoInterfaz;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTabla;
import com.labora.group.sigep.advanced.dominio.utilitarios.LocalDateTimeUtil;
import com.labora.group.sigep.advanced.presentacion.controlador.excepciones.LegajoInterfazNoEncontrada;
import com.labora.group.sigep.advanced.presentacion.dto.GenericoDto;
import com.labora.group.sigep.advanced.presentacion.dto.legajo.interfaz.LegajoInterfazRqDto;
import com.labora.group.sigep.advanced.presentacion.dto.legajo.interfaz.LegajoInterfazRsDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
public class LegajoInterfazMapeo {
    private final LegajoTablaServicio servicio;

    public LegajoInterfaz enModelo(LegajoInterfazRqDto rq) {
        return LegajoInterfaz.builder()
                .idLegajoContenido(rq.getId())
                .legajoTabla(servicio.buscarPorDescripcion(rq.getInterfaz())
                        .map(x -> LegajoTabla.builder()
                                .id(x.getId())
                                .build())
                        .orElseThrow(LegajoInterfazNoEncontrada::new))
                .build();
    }

    public LegajoInterfazRsDto enResponse(LegajoInterfaz rq) {
        var contenido = rq.getLegajoContenido();
        var seccion = contenido.getLegajoSeccion();
        var tipo = seccion.getLegajoTipo();

        return LegajoInterfazRsDto.builder()
                .id(rq.getIdLegajoContenido())
                .interfaz(rq.getLegajoTabla().getDescripcion())
                .tipo(GenericoDto.builder()
                        .id(tipo.getId())
                        .descripcion(tipo.getDescripcion())
                        .abreviatura(tipo.getAbreviatura())
                        .build())
                .seccion(GenericoDto.builder()
                        .id(seccion.getId())
                        .descripcion(seccion.getDescripcion())
                        .abreviatura(seccion.getAbreviatura())
                        .build())
                .contenido(GenericoDto.builder()
                        .id(contenido.getId())
                        .descripcion(contenido.getDescripcion())
                        .abreviatura(contenido.getAbreviatura())
                        .build())
                .estadoMigracion(Optional.ofNullable(rq.getIdEstadoMigracion())
                        .map(EstadoEnum::buscarPorId)
                        .orElse(EstadoEnum.NO_EJECUTADO)
                        .valor())
                .fechaInicioMigracion(Optional.ofNullable(rq.getFechaInicioMigracion())
                        .map(LocalDateTimeUtil::enCadena)
                        .orElse("-"))
                .fechaFinMigracion(Optional.ofNullable(rq.getFechaFinMigracion())
                        .map(LocalDateTimeUtil::enCadena)
                        .orElse("-"))
                .build();
    }
}