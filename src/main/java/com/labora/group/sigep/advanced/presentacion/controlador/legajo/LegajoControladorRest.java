package com.labora.group.sigep.advanced.presentacion.controlador.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.empleado.EmpleadoServicio;
import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoMantenimientoServicio;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoCreacionRqDto;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento.LegajoEdicionDto;
import com.labora.group.sigep.advanced.aplicacion.excepciones.AltaNoExisteExcepcion;
import com.labora.group.sigep.advanced.aplicacion.excepciones.ArchivoVacioExcepcion;
import com.labora.group.sigep.advanced.aplicacion.excepciones.EmpleadoNoExisteExcepcion;
import com.labora.group.sigep.advanced.aplicacion.excepciones.ExtensionInvalidaExcepcion;
import com.labora.group.sigep.advanced.dominio.constantes.CarpetaEnum;
import com.labora.group.sigep.advanced.dominio.constantes.Constantes;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipoDocumento;
import com.labora.group.sigep.advanced.dominio.modelo.Usuario;
import com.labora.group.sigep.advanced.dominio.utilitarios.FileUtil;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;

import static java.util.Optional.ofNullable;

@RestController
@RequestMapping(Url.API + Url.LEGAJO)
@RequiredArgsConstructor
@Slf4j
public class LegajoControladorRest {
    private final LegajoMantenimientoServicio servicio;
    private final EmpleadoServicio empleadoServicio;

    @PostMapping
    public ResponseEntity<?> crear(@Valid @ModelAttribute LegajoCreacionRqDto rq,
                                   HttpSession session) throws Exception {
        var usuario = ofNullable(session.getAttribute(Constantes.USUARIO_SESION))
                .filter(Usuario.class::isInstance)
                .map(Usuario.class::cast)
                .orElseThrow();

        var nombreArchivo = crearArchivo(rq.getArchivo(), rq.getIdAlta());
        rq.setRutaArchivo(nombreArchivo);
        rq.setIdEstado(EstadoEnum.VIGENTE.id());
        rq.setIdUsuario(usuario.getId());

        var rpta = servicio.crear(rq);
        if(rpta.isPresent())
            return ResponseEntity.status(HttpStatus.CREATED).body(rpta.get());

        eliminarArchivo(rq.getIdAlta(), rq.getRutaArchivo());
        return ResponseEntity.badRequest().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable int id,
                                    @Valid @ModelAttribute LegajoEdicionDto rq,
                                    HttpSession session) throws Exception {
        var busqueda = servicio.buscarPorId(id);
        if(busqueda.isEmpty())
            return ResponseEntity.notFound().build();
        var obj = busqueda.get();
        var usuario = ofNullable(session.getAttribute(Constantes.USUARIO_SESION))
                .filter(Usuario.class::isInstance)
                .map(Usuario.class::cast)
                .orElseThrow();

        var tipoDocumento = new LegajoTipoDocumento(rq.getIdTipoDocumento());
        var nombreArchivo = crearArchivo(rq.getArchivo(), obj.getIdAlta());
        obj.setFechaArchivo(rq.getFechaArchivo());
        obj.setLegajoTipoDocumento(tipoDocumento);
        obj.setNombreArchivo(rq.getDescripcion());
        obj.setRutaArchivo(nombreArchivo);
        obj.setUsuarioEdicion(new Usuario(usuario.getId()));
        obj.setFechaEdicion(LocalDate.now());

        var rpta = servicio.editar(obj);
        if(rpta.isPresent())
            return ResponseEntity.status(HttpStatus.CREATED).body(rpta.get());

        eliminarArchivo(obj.getIdAlta(), nombreArchivo);
        return ResponseEntity.badRequest().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if(servicio.eliminarPorId(id))
            return ResponseEntity.noContent().build();
        return ResponseEntity.badRequest().build();
    }

    private String crearArchivo(MultipartFile archivo, int idAlta)
            throws IOException {
        if(archivo.isEmpty())
            throw new ArchivoVacioExcepcion();

        String contentType = archivo.getContentType();
        if(!"application/pdf".equals(contentType))
            throw new ExtensionInvalidaExcepcion();

        var empleado = empleadoServicio.buscarPorIdAlta(idAlta)
                .orElseThrow(EmpleadoNoExisteExcepcion::new);

        var nroIdentidad = empleado.getNumeroIdentidad();
        var carpetaDestino = new File(CarpetaEnum.LEGAJO.ruta(nroIdentidad));
        if(!carpetaDestino.exists())
            carpetaDestino.mkdirs();

        var nombreArchivo = FileUtil.getNombreArchivoUnico(".pdf");
        var rutaArchivo = CarpetaEnum.LEGAJO.ruta(nroIdentidad, nombreArchivo);
        var path = Paths.get(rutaArchivo);

        Files.copy(archivo.getInputStream(), path);
        return nombreArchivo;
    }

    private void eliminarArchivo(int idAlta, String nombreArchivo)
            throws IOException {
        var empleado = empleadoServicio.buscarPorIdAlta(idAlta)
                .orElseThrow(AltaNoExisteExcepcion::new);
        var nroIdentidad = empleado.getNumeroIdentidad();
        var rutaArchivo = CarpetaEnum.LEGAJO.ruta(nroIdentidad, nombreArchivo);
        var path = Paths.get(rutaArchivo);
        Files.delete(path);
    }
}