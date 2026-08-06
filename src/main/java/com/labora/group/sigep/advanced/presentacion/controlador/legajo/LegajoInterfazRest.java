package com.labora.group.sigep.advanced.presentacion.controlador.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.*;
import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import com.labora.group.sigep.advanced.presentacion.controlador.mapeo.LegajoInterfazMapeo;
import com.labora.group.sigep.advanced.presentacion.dto.legajo.interfaz.LegajoInterfazRqDto;
import com.labora.group.sigep.advanced.presentacion.dto.legajo.interfaz.LegajoInterfazRsDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static java.util.Collections.singletonMap;
import static java.util.Optional.ofNullable;

@RestController
@RequestMapping(Url.API + Url.LEGAJO_INTERFACES)
@RequiredArgsConstructor
@SuppressWarnings("unused")
public class LegajoInterfazRest {
    private final LegajoInterfazMantenimientoServicio servicio;
    private final LegajoTipoMantenimientoServicio tipoServicio;
    private final LegajoSeccionMantenimientoServicio seccionServicio;
    private final LegajoContenidoMantenimientoServicio contenidoServicio;
    private final LegajoTablaServicio tablaServicio;
    private final LegajoMigracionServicio migracionServicio;
    private final LegajoInterfazMapeo mapeo;

    @GetMapping
    public List<LegajoInterfazRsDto> listado() {
        return servicio.listar()
                .stream()
                .map(mapeo::enResponse)
                .toList();
    }

    @PostMapping
    public ResponseEntity<?> guardar(
            @RequestBody LegajoInterfazRqDto rq) {
        var tabla = servicio.buscarPorDescripcion(rq.getInterfaz());
        if(tabla.isPresent() && rq.getId() != tabla.get().getIdLegajoContenido())
            return ResponseEntity.badRequest()
                    .body(singletonMap("error", "¡Interfaz en uso!"));

        return ofNullable(rq)
                .map(mapeo::enModelo)
                .flatMap(servicio::guardar)
                .map(x -> ResponseEntity.ok().build())
                .orElseThrow();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPorId(@PathVariable int id) {
        if(servicio.buscarPorId(id).isEmpty())
            return ResponseEntity.notFound().build();
        servicio.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/migrar/{id}")
    public ResponseEntity<?> migrar(@PathVariable Integer id) {
        migracionServicio.migrar(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/tipos")
    public List<ComboDto> tipos() {
        return tipoServicio.listarVigentes()
                .stream()
                .map(x -> ComboDto.builder()
                        .id(x.getId())
                        .descripcion(x.getDescripcion())
                        .abreviatura(x.getAbreviatura())
                        .build())
                .toList();
    }

    @GetMapping("/secciones/{idLegajoTipo}")
    public List<ComboDto> secciones(@PathVariable int idLegajoTipo) {
        return seccionServicio.listarVigentesPorIdLegajoTipo(idLegajoTipo)
                .stream()
                .map(x -> ComboDto.builder()
                        .id(x.getId())
                        .descripcion(x.getDescripcion())
                        .abreviatura(x.getAbreviatura())
                        .build())
                .toList();
    }

    @GetMapping("/contenidos/{idLegajoSeccion}")
    public List<ComboDto> contenidos(@PathVariable int idLegajoSeccion) {
        return contenidoServicio.listarVigentesPorLegajoSeccion(idLegajoSeccion)
                .stream()
                .map(x -> ComboDto.builder()
                        .id(x.getId())
                        .descripcion(x.getDescripcion())
                        .abreviatura(x.getAbreviatura())
                        .build())
                .toList();
    }

    @GetMapping("/tablas")
    public List<ComboDto> tablas() {
        return tablaServicio.listarVigentes()
                .stream()
                .map(x -> ComboDto.builder()
                        .id(x.getId())
                        .descripcion(x.getDescripcion())
                        .abreviatura(x.getDescripcion())
                        .build())
                .toList();
    }
}