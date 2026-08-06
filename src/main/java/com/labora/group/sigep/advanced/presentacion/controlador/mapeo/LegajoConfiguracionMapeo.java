package com.labora.group.sigep.advanced.presentacion.controlador.mapeo;

import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoContenido;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;
import com.labora.group.sigep.advanced.presentacion.dto.legajo.configuracion.*;
import org.springframework.stereotype.Component;

@Component
public class LegajoConfiguracionMapeo {
    public LegajoTipo enEntidad(LegajoTipoRq entidad) {
        return LegajoTipo.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .estado(EstadoEnum.buscarPorValor(entidad.getEstado())
                        .map(EstadoEnum::entidad)
                        .orElse(null))
                .build();
    }

    public LegajoTipoRs enRs(LegajoTipo entidad) {
        return LegajoTipoRs.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .estado(EstadoEnum.buscarPorId(entidad.getIdEstado()).valor())
                .build();
    }

    public LegajoSeccion enEntidad(LegajoSeccionRq entidad) {
        return LegajoSeccion.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .observaciones(entidad.getObservaciones())
                .numeracion(entidad.getNumeracion())
                .legajoTipo(new LegajoTipo(entidad.getTipoLegajo()))
                .estado(EstadoEnum.buscarPorValor(entidad.getEstado())
                        .map(EstadoEnum::entidad)
                        .orElse(null))
                .build();
    }

    public LegajoSeccionRs enRs(LegajoSeccion entidad) {
        return LegajoSeccionRs.builder()
                .id(entidad.getId())
                .numeracion(entidad.getNumeracion())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .observaciones(entidad.getObservaciones())
                .estado(EstadoEnum.buscarPorId(entidad.getIdEstado()).valor())
                .build();
    }

    public LegajoContenido enEntidad(LegajoContenidoRq entidad) {
        return LegajoContenido.builder()
                .id(entidad.getId())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .observaciones(entidad.getObservaciones())
                .numeracion(entidad.getNumeracion())
                .legajoSeccion(new LegajoSeccion(entidad.getSeccionLegajo()))
                .porEntidad(entidad.getEntidad())
                .obligatorio(entidad.getObligatorio())
                .estado(EstadoEnum.buscarPorValor(entidad.getEstado())
                        .map(EstadoEnum::entidad)
                        .orElse(null))
                .build();
    }

    public LegajoContenidoRs enRs(LegajoContenido entidad) {
        return LegajoContenidoRs.builder()
                .id(entidad.getId())
                .numeracion(entidad.getNumeracion())
                .descripcion(entidad.getDescripcion())
                .abreviatura(entidad.getAbreviatura())
                .observaciones(entidad.getObservaciones())
                .porEntidad(entidad.getPorEntidad())
                .obligatorio(entidad.getObligatorio())
                .estado(EstadoEnum.buscarPorId(entidad.getIdEstado()).valor())
                .build();
    }
}