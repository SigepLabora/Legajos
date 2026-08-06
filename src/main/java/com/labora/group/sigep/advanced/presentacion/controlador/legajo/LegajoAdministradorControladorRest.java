package com.labora.group.sigep.advanced.presentacion.controlador.legajo;

import com.labora.group.sigep.advanced.dominio.constantes.*;
import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.ContenidoSeccionDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.DatosPersonalesDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.LegajoAdminRqDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.LegajoAdminRsDto;
import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoAdminServicio;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import java.io.File;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(Url.API + Url.LEGAJO_ADMINISTRADOR)
@RequiredArgsConstructor
public class LegajoAdministradorControladorRest {
    private final LegajoAdminServicio servicio;

    @GetMapping(Url.LEGAJO_ADMINISTRADOR)
    public String inicio() {
        return Html.LEGAJO_ADMINISTRADOR;
    }

    @PostMapping(Url.ESTADOS_POR_EMPLEADO)
    public ResponseEntity<List<ComboDto>> estadosPorEmpleado() {
        var estados = List.of(
                new ComboDto(EstadoEnum.VIGENTE.id(), "Activo", "Activo"),
                new ComboDto(EstadoEnum.NO_VIGENTE.id(), "Pasivo", "Pasivo"),
                new ComboDto(EstadoEnum.TODOS.id(), "Todos", "Todos")
        );
        return ResponseEntity.ok(estados);
    }

    @PostMapping(Url.ESTADOS_POR_LEGAJO)
    public ResponseEntity<List<ComboDto>> estadosPorLegajo() {
        var estados = List.of(
                new ComboDto(EstadoEnum.TODOS.id(), "Todos", "Todos")
        );
        return ResponseEntity.ok(estados);
    }

    @PostMapping(Url.CONTAR)
    public int contar(@RequestBody LegajoAdminRqDto filtro) {
        return servicio.contar(filtro);
    }

    @PostMapping(Url.LISTAR)
    public List<LegajoAdminRsDto> listar(@RequestBody LegajoAdminRqDto filtro) {
        return servicio.listar(filtro);
    }

    @PostMapping(Url.BARRA + "ver-file" + Url.BARRA + "{id}")
    public ResponseEntity<DatosPersonalesDto> verFile(HttpSession session, @PathVariable int id) {
        session.setAttribute(Constantes.ID_EMPLEADO, id);
        Optional<DatosPersonalesDto> datosPersonalesDto = servicio.obtenerDatosPersonalesPorIdEmpleado(id);
        if(datosPersonalesDto.isPresent())
            return ResponseEntity.ok(datosPersonalesDto.get());
        return ResponseEntity.notFound().build();
    }

    @PostMapping(Url.BARRA + "ver-seccion" + Url.BARRA + "{id}")
    public List<ContenidoSeccionDto> verSeccion(HttpSession session,
                                                @PathVariable int id,
                                                @RequestParam int idAlta) {
        return servicio.obtenerContenidoYLegajosPorIdSeccionEIdAlta(id, idAlta);
    }

    @GetMapping(Url.BARRA + "pdf")
    public ResponseEntity<Resource> getPdf(@RequestParam String numeroIdentidad,
                                           @RequestParam String rutaArchivo) {
        var sep = CarpetaEnum.SEPARADOR;
        var rutaBase = CarpetaEnum.LEGAJO.ruta() + sep;
        var ruta = rutaBase + numeroIdentidad + sep + rutaArchivo;
        File pdfFile = new File(ruta);

        if(pdfFile.exists()) {
            final String disposicion = "inline; filename=documento.pdf";
            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION, disposicion);

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(new FileSystemResource(pdfFile));
        } else
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}