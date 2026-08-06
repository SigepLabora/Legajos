package com.labora.group.sigep.advanced.aplicacion.mapeo;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoCreacionRqDto;
import com.labora.group.sigep.advanced.dominio.modelo.*;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class LegajoMantenimientoMapeo {
    public Legajo enEntidad(LegajoCreacionRqDto rq) {
        return Legajo.builder()
                .legajoContenido(new LegajoContenido(rq.getIdContenido()))
                .legajoTipoDocumento(new LegajoTipoDocumento(rq.getIdTipoDocumento()))
                .alta(new Alta(rq.getIdAlta()))
                .estado(new Estado(rq.getIdEstado()))
                .nombreArchivo(rq.getDescripcion())
                .rutaArchivo(rq.getRutaArchivo())
                .fechaArchivo(rq.getFechaArchivo())
                .usuarioCreacion(new Usuario(rq.getIdUsuario()))
                .fechaCreacion(LocalDate.now())
                .build();
    }
}