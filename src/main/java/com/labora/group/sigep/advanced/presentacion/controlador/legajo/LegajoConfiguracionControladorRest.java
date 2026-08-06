package com.labora.group.sigep.advanced.presentacion.controlador.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoContenidoServicio;
import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoSeccionServicio;
import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoTipoServicio;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import com.labora.group.sigep.advanced.presentacion.controlador.mapeo.LegajoConfiguracionMapeo;
import com.labora.group.sigep.advanced.presentacion.dto.legajo.configuracion.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(Url.API + Url.LEGAJO_CONFIGURACION)
@RequiredArgsConstructor
public class LegajoConfiguracionControladorRest {
    private final LegajoTipoServicio legajoTipoServicio;
    private final LegajoSeccionServicio legajoSeccionServicio;
    private final LegajoContenidoServicio legajoContenidoServicio;
    private final LegajoConfiguracionMapeo mapeo;

    @GetMapping("/tipos")
    public List<LegajoTipoRs> tipos() {
        return legajoTipoServicio.listar()
                .stream()
                .map(mapeo::enRs)
                .toList();
    }

    @GetMapping("/tipos/{id}")
    public ResponseEntity<LegajoTipoRs> tipos(@PathVariable Integer id) {
        return legajoTipoServicio.buscarPorId(id)
                .map(mapeo::enRs)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tipos/{id}/secciones")
    public List<LegajoSeccionRs> secciones(@PathVariable int id) {
        return legajoSeccionServicio.listarPorIdLegajoTipo(id)
                .stream()
                .map(mapeo::enRs)
                .toList();
    }

    @GetMapping("/secciones/{id}")
    public ResponseEntity<LegajoSeccionRs> secciones(@PathVariable Integer id) {
        return legajoSeccionServicio.buscarPorId(id)
                .map(mapeo::enRs)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/secciones/{id}/contenidos")
    public List<LegajoContenidoRs> contenidos(@PathVariable int id) {
        return legajoContenidoServicio.listarPorIdLegajoSeccion(id)
                .stream()
                .map(mapeo::enRs)
                .toList();
    }

    @GetMapping("/contenidos/{id}")
    public ResponseEntity<LegajoContenidoRs> contenidos(@PathVariable Integer id) {
        return legajoContenidoServicio.buscarPorId(id)
                .map(mapeo::enRs)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/tipos")
    public ResponseEntity<LegajoTipoRs> crearTipo(
            @Valid @RequestBody LegajoTipoRq rq) {
        var rpta = legajoTipoServicio.crear(mapeo.enEntidad(rq));
        if(rpta.isEmpty())
            return ResponseEntity.badRequest().build();
        return rpta.map(mapeo::enRs)
                .map(x -> ResponseEntity.status(HttpStatus.CREATED).body(x))
                .orElseThrow();
    }

    @PutMapping("/tipos/{id}")
    public ResponseEntity<LegajoTipoRs> editarTipo(
            @PathVariable Integer id, @Valid @RequestBody LegajoTipoRq rq) {
        var busqueda = legajoTipoServicio.buscarPorId(id);
        if(busqueda.isEmpty())
            return ResponseEntity.notFound().build();

        rq.setId(id);
        var rpta = legajoTipoServicio.editar(mapeo.enEntidad(rq));
        if(rpta.isEmpty())
            return ResponseEntity.badRequest().build();
        return rpta.map(mapeo::enRs)
                .map(ResponseEntity::ok)
                .orElseThrow();
    }

    @DeleteMapping("/tipos/{id}")
    public ResponseEntity<LegajoTipoRs> eliminarTipo(@PathVariable Integer id) {
        var busqueda = legajoTipoServicio.buscarPorId(id);
        if(busqueda.isEmpty())
            return ResponseEntity.notFound().build();

        legajoTipoServicio.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/secciones")
    public ResponseEntity<LegajoSeccionRs> crearSeccion(
            @Valid @RequestBody LegajoSeccionRq rq) {
        var rpta = legajoSeccionServicio.crear(mapeo.enEntidad(rq));
        if(rpta.isEmpty())
            return ResponseEntity.badRequest().build();
        return rpta.map(mapeo::enRs)
                .map(x -> ResponseEntity.status(HttpStatus.CREATED).body(x))
                .orElseThrow();
    }

    @PutMapping("/secciones/{id}")
    public ResponseEntity<LegajoSeccionRs> editarSeccion(
            @PathVariable Integer id, @Valid @RequestBody LegajoSeccionRq rq) {
        var busqueda = legajoSeccionServicio.buscarPorId(id);
        if(busqueda.isEmpty())
            return ResponseEntity.notFound().build();

        rq.setId(id);
        var rpta = legajoSeccionServicio.editar(mapeo.enEntidad(rq));
        if(rpta.isEmpty())
            return ResponseEntity.badRequest().build();
        return rpta.map(mapeo::enRs)
                .map(ResponseEntity::ok)
                .orElseThrow();
    }

    @DeleteMapping("/secciones/{id}")
    public ResponseEntity<LegajoSeccionRs> eliminarSeccion(
            @PathVariable Integer id) {
        var busqueda = legajoSeccionServicio.buscarPorId(id);
        if(busqueda.isEmpty())
            return ResponseEntity.notFound().build();

        legajoSeccionServicio.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/contenidos")
    public ResponseEntity<LegajoContenidoRs> crearContenido(
            @Valid @RequestBody LegajoContenidoRq rq) {
        var rpta = legajoContenidoServicio.crear(mapeo.enEntidad(rq));
        if(rpta.isEmpty())
            return ResponseEntity.badRequest().build();
        return rpta.map(mapeo::enRs)
                .map(x -> ResponseEntity.status(HttpStatus.CREATED).body(x))
                .orElseThrow();
    }

    @PutMapping("/contenidos/{id}")
    public ResponseEntity<LegajoContenidoRs> editarContenido(
            @PathVariable Integer id, @Valid @RequestBody LegajoContenidoRq rq) {
        var busqueda = legajoContenidoServicio.buscarPorId(id);
        if(busqueda.isEmpty())
            return ResponseEntity.notFound().build();

        rq.setId(id);
        var rpta = legajoContenidoServicio.editar(mapeo.enEntidad(rq));
        if(rpta.isEmpty())
            return ResponseEntity.badRequest().build();
        return rpta.map(mapeo::enRs)
                .map(ResponseEntity::ok)
                .orElseThrow();
    }

    @DeleteMapping("/contenidos/{id}")
    public ResponseEntity<LegajoContenidoRs> eliminarContenido(
            @PathVariable Integer id) {
        var busqueda = legajoContenidoServicio.buscarPorId(id);
        if(busqueda.isEmpty())
            return ResponseEntity.notFound().build();

        legajoContenidoServicio.eliminarPorId(id);
        return ResponseEntity.noContent().build();
    }
}