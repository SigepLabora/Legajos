package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoMigracionServicio;
import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.migracion.MigracionTransaccionServicio;
import com.labora.group.sigep.advanced.aplicacion.excepciones.InterfazNoExisteExcepcion;
import com.labora.group.sigep.advanced.dominio.constantes.CarpetaEnum;
import com.labora.group.sigep.advanced.dominio.constantes.ClaseIncidenciaEnum;
import com.labora.group.sigep.advanced.dominio.constantes.LegajoTablaEnum;
import com.labora.group.sigep.advanced.dominio.constantes.TipoConocimientoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.*;
import com.labora.group.sigep.advanced.dominio.repositorio.*;
import com.labora.group.sigep.advanced.dominio.utilitarios.FileUtil;
import com.labora.group.sigep.advanced.infraestructura.propiedades.RutasVo;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

import static com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum.*;
import static com.labora.group.sigep.advanced.dominio.constantes.LegajoTipoDocumentoEnum.COPIA_SIMPLE;
import static com.labora.group.sigep.advanced.dominio.constantes.TipoConocimientoEnum.*;
import static com.labora.group.sigep.advanced.dominio.utilitarios.StringUtil.tieneDatos;
import static com.labora.group.sigep.advanced.dominio.constantes.ClaseIncidenciaEnum.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class LegajoMigracionServicioImpl implements LegajoMigracionServicio {
    @Qualifier("migracionAltaTransaccion")
    private final MigracionTransaccionServicio migracionAltaServicio;

    @Qualifier("migracionFormacionBasicaEmpleadoTransaccion")
    private final MigracionTransaccionServicio migracionFormacionBasicaServicio;

    @Qualifier("migracionFormacionSuperiorEmpleadoTransaccion")
    private final MigracionTransaccionServicio migracionFormacionSuperiorServicio;

    @Qualifier("migracionFormacionPosgradoEmpleadoTransaccion")
    private final MigracionTransaccionServicio migracionFormacionPosgradoServicio;

    @Qualifier("migracionConocimientoEmpleadoTransaccion")
    private final MigracionTransaccionServicio migracionConocimientoServicio;

    @Qualifier("migracionExperienciaEmpleadoTransaccion")
    private final MigracionTransaccionServicio migracionExperienciaServicio;

    @Qualifier("migracionAltaRenovacionTransaccion")
    private final MigracionTransaccionServicio migracionAltaRenovacionServicio;

    @Qualifier("migracionBajaTransaccion")
    private final MigracionTransaccionServicio migracionBajaServicio;

    @Qualifier("incidenciaTransaccion")
    private final MigracionTransaccionServicio incidenciaServicio;

    @Qualifier("migracionDesplazamientoTransaccion")
    private final MigracionTransaccionServicio desplazamientoServicio;

    private final RutasVo rutas;
    private final LegajoInterfazRepositorio repositorio;
    private final AltaRepositorio altaRepositorio;
    private final ExperienciaEmpleadoRepositorio experienciaRepositorio;
    private final FormacionBasicaEmpleadoRepositorio formacionBasicaRepositorio;
    private final FormacionSuperiorEmpleadoRepositorio formacionSuperiorRepositorio;
    private final FormacionPosgradoEmpleadoRepositorio formacionPosgradoRepositorio;
    private final ConocimientoEmpleadoRepositorio conocimientoRepositorio;
    private final AltaRenovacionRepositorio altaRenovacionRepositorio;
    private final IncidenciaRepositorio incidenciaRepositorio;
    private final DesplazamientoRepositorio desplazamientoRepositorio;

    @Override
    @Async
    public void migrar(Integer idLegajoContenido) {
        var tabla = Optional.ofNullable(idLegajoContenido)
                .flatMap(repositorio::buscarPorId)
                .map(LegajoInterfaz::getIdLegajoTabla)
                .map(LegajoTablaEnum::porId)
                .orElseThrow(InterfazNoExisteExcepcion::new);

        final var id = idLegajoContenido;
        repositorio.editarInicioMigracion(id, ahora(), enProgreso());
        repositorio.editarFinMigracion(id, null, enProgreso());

        migrar(tabla, id);

        repositorio.editarFinMigracion(id, ahora(), culminado());
    }

    private void migrar(LegajoTablaEnum tabla, Integer idLegajoContenido) {
        switch(tabla) {
            case FORMACION_BASICA -> formacionBasica(idLegajoContenido);
            case FORMACION_SUPERIOR -> formacionSuperior(idLegajoContenido);
            case FORMACION_POSGRADO -> formacionPosgrado(idLegajoContenido);
            case CONOCIMIENTOS_ESPECIALIZADOS ->
                    conocimientosEspecializados(idLegajoContenido);
            case CONOCIMIENTOS_TECNICOS ->
                    conocimientosTecnicos(idLegajoContenido);
            case CONOCIMIENTOS_OTROS -> {
                conocimientosOfimatica(idLegajoContenido);
                conocimientosIdioma(idLegajoContenido);
            }
            case EXPERIENCIA_LABORAL -> experienciaLaboral(idLegajoContenido);
            case ALTAS -> altas(idLegajoContenido);
            case RENOVACIONES -> renovaciones(idLegajoContenido);
            case BAJAS -> bajas(idLegajoContenido);
            case DESPLAZAMIENTOS -> desplazamientos(idLegajoContenido);
            case VACACIONES -> vacaciones(idLegajoContenido);
            case LICENCIAS -> licencias(idLegajoContenido);
            case DESCANSOS_MEDICOS -> descansosMedicos(idLegajoContenido);
        }
    }

    private void formacionBasica(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaFormacionBasicaEmpleado().servidor();
        formacionBasicaRepositorio.listarNoMigrados()
                .stream()
                .filter(x -> tieneDatos(x.getRutaSustento()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x.getEmpleado().getAltas().getFirst())
                        .nombreArchivo(x.getRutaSustento())
                        .rutaArchivo(x.getRutaSustento())
                        .fechaArchivo(obtenerOCompletar(x.getFechaInicio())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, migracionFormacionBasicaServicio))
                .forEach(Migracion::migrar);
    }

    private void formacionSuperior(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaFormacionSuperiorEmpleado().servidor();
        formacionSuperiorRepositorio.listarNoMigrados()
                .stream()
                .filter(x -> tieneDatos(x.getRutaSustento()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x.getEmpleado().getAltas().getFirst())
                        .nombreArchivo(x.getRutaSustento())
                        .rutaArchivo(x.getRutaSustento())
                        .fechaArchivo(obtenerOCompletar(x.getFechaInicio())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, migracionFormacionSuperiorServicio))
                .forEach(Migracion::migrar);
    }

    private void formacionPosgrado(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaFormacionPosgradoEmpleado().servidor();
        formacionPosgradoRepositorio.listarNoMigrados()
                .stream()
                .filter(x -> tieneDatos(x.getRutaSustento()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x.getEmpleado().getAltas().getFirst())
                        .nombreArchivo(x.getRutaSustento())
                        .rutaArchivo(x.getRutaSustento())
                        .fechaArchivo(obtenerOCompletar(x.getFechaInicio())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, migracionFormacionPosgradoServicio))
                .forEach(Migracion::migrar);
    }

    private void conocimientosEspecializados(Integer idLegajoContenido) {
        var base = rutas.getRutaConocimientosEspecializadosEmpleado().servidor();
        conocimientos(base, idLegajoContenido, ESPECIALIZADO);
    }

    private void conocimientosTecnicos(Integer idLegajoContenido) {
        var base = rutas.getRutaConocimientosTecnicosEmpleado().servidor();
        conocimientos(base, idLegajoContenido, TECNICO);
    }

    private void conocimientosOfimatica(Integer idLegajoContenido) {
        var base = rutas.getRutaConocimientosOfimaticaEmpleado().servidor();
        conocimientos(base, idLegajoContenido, OFIMATICA);
    }

    private void conocimientosIdioma(Integer idLegajoContenido) {
        var base = rutas.getRutaConocimientosIdiomasEmpleado().servidor();
        conocimientos(base, idLegajoContenido, IDIOMA);
    }

    private void conocimientos(String rutaBase, Integer idLegajoContenido,
                               TipoConocimientoEnum tipoConocimiento) {
        conocimientoRepositorio.listarNoMigradosPorTipo(tipoConocimiento)
                .stream()
                .filter(x -> tieneDatos(x.getRutaSustento()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x.getEmpleado().getAltas().getFirst())
                        .nombreArchivo(x.getRutaSustento())
                        .rutaArchivo(x.getRutaSustento())
                        .fechaArchivo(obtenerOCompletar(x.getFechaInicio())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, migracionConocimientoServicio))
                .forEach(Migracion::migrar);
    }

    private void experienciaLaboral(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaExperienciaEmpleado().servidor();
        experienciaRepositorio.listarNoMigrados()
                .stream()
                .filter(x -> tieneDatos(x.getRutaSustento()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x.getEmpleado().getAltas().getFirst())
                        .nombreArchivo(x.getRutaSustento())
                        .rutaArchivo(x.getRutaSustento())
                        .fechaArchivo(obtenerOCompletar(x.getFechaInicio())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, migracionExperienciaServicio))
                .forEach(Migracion::migrar);
    }

    public void altas(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaContratosEmpleado().servidor();
        altaRepositorio.listarContratosNoMigrados()
                .stream()
                .filter(x -> tieneDatos(x.getRutaContrato()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x)
                        .nombreArchivo(x.getCodigoContrato())
                        .rutaArchivo(x.getRutaContrato())
                        .fechaArchivo(obtenerOCompletar(x.getFechaIngreso())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, migracionAltaServicio))
                .forEach(Migracion::migrar);
    }

    private void renovaciones(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaRenovacionesEmpleado().servidor();
        altaRenovacionRepositorio.listarNoMigrados()
                .stream()
                .filter(x -> tieneDatos(x.getRutaSustento()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x.getAlta())
                        .nombreArchivo(x.getCodigo())
                        .rutaArchivo(x.getRutaSustento())
                        .fechaArchivo(obtenerOCompletar(x.getFechaInicio())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, migracionAltaRenovacionServicio))
                .forEach(Migracion::migrar);
    }

    private void bajas(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaBajasEmpleado().servidor();
        altaRepositorio.listarBajasNoMigradas()
                .stream()
                .filter(x -> tieneDatos(x.getRutaDocumentoBaja()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x)
                        .nombreArchivo(x.getNumeroDocumentoBaja())
                        .rutaArchivo(x.getRutaDocumentoBaja())
                        .fechaArchivo(obtenerOCompletar(x.getFechaCese())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, migracionBajaServicio))
                .forEach(Migracion::migrar);
    }

    private void desplazamientos(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaDesplazamientosEmpleado().servidor();
        desplazamientoRepositorio.listarNoMigrados()
                .stream()
                .filter(x -> tieneDatos(x.getRutaInformePersonal()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x.getAlta())
                        .nombreArchivo(x.getNumeroInformePersonal())
                        .rutaArchivo(x.getRutaInformePersonal())
                        .fechaArchivo(obtenerOCompletar(x.getFechaInformePersonal())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, desplazamientoServicio))
                .forEach(Migracion::migrar);
    }

    private void vacaciones(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaVacacionesEmpleado().servidor();
        incidencia(rutaBase, idLegajoContenido, VACACIONES);
    }

    private void licencias(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaLicenciasEmpleado().servidor();
        incidencia(rutaBase, idLegajoContenido, LICENCIAS);
    }

    private void descansosMedicos(Integer idLegajoContenido) {
        final var rutaBase = rutas.getRutaDescansosMedicosEmpleado().servidor();
        incidencia(rutaBase, idLegajoContenido, DESCANSOS_MEDICOS);
    }

    private void incidencia(String rutaBase, Integer idLegajoContenido,
                            ClaseIncidenciaEnum claseIncidencia) {
        incidenciaRepositorio.listarNoMigradosPorClase(claseIncidencia)
                .stream()
                .filter(x -> tieneDatos(x.getRutaSustentoRecepcion()))
                .map(x -> this.getLegajoPlantilla(idLegajoContenido)
                        .id(x.getId())
                        .alta(x.getAlta())
                        .nombreArchivo(x.getRutaSustentoRecepcion())
                        .rutaArchivo(x.getRutaSustentoRecepcion())
                        .fechaArchivo(obtenerOCompletar(x.getFechaInicio())))
                .filter(legajo -> copiar(legajo, rutaBase))
                .map(x -> migracion(x, incidenciaServicio))
                .forEach(Migracion::migrar);
    }

    private Legajo getLegajoPlantilla(Integer idLegajoContenido) {
        return Legajo.builder()
                .idLegajoContenido(idLegajoContenido)
                .legajoContenido(LegajoContenido.builder()
                        .id(idLegajoContenido)
                        .build())
                .legajoTipoDocumento(LegajoTipoDocumento.builder()
                        .id(COPIA_SIMPLE.id())
                        .build())
                .estado(Estado.builder()
                        .id(VIGENTE.id())
                        .build())
                .build();
    }

    private boolean copiar(Legajo legajo, String rutaOrigen) {
        var archivoOrigen = Optional.of(rutaOrigen)
                .map(x -> x + legajo.getRutaArchivo())
                .map(File::new)
                .filter(File::exists);
        if(archivoOrigen.isEmpty()) {
            log.debug("\n-------------- Archivo de origen no existe --------------" +
                            "\nrutaOrigen: {}" +
                            "\narchivo{}" +
                            "\n---------------------------------------------------------",
                    rutaOrigen, legajo.getRutaArchivo());
            return false;
        }

        var nroIdentidad = legajo.getNumeroIdentidad();
        var carpetaLegajo = new File(CarpetaEnum.LEGAJO.ruta(nroIdentidad));
        if(!carpetaLegajo.exists())
            carpetaLegajo.mkdirs();

        var nombreArchivo = legajo.getRutaArchivo();
        var rutaLegajo = CarpetaEnum.LEGAJO.ruta(nroIdentidad, nombreArchivo);

        var copiado = FileUtil.copiar(archivoOrigen.get(), rutaLegajo);
        log.debug("---------------> Copia de archivo de origen a Legajo = {}", copiado);
        return copiado;
    }

    private LocalDate obtenerOCompletar(LocalDate x) {
        if(x == null)
            return LocalDate.now();
        return x;
    }

    private Migracion migracion(
            Legajo legajo, MigracionTransaccionServicio servicio) {
        final var id = legajo.getId();
        legajo.setId(null);
        return new Migracion(id, legajo, servicio);
    }

    @RequiredArgsConstructor
    @Getter
    private class Migracion {
        private final Integer id;
        private final Legajo legajo;
        private final MigracionTransaccionServicio servicio;

        private void migrar() {
            try {
                servicio.migrar(legajo, id);
            } catch(Exception e) {
                log.error(e.getMessage());
            }
        }
    }

    private LocalDateTime ahora() {
        return LocalDateTime.now();
    }

    private Estado enProgreso() {
        return EN_PROGRESO.entidad();
    }

    private Estado culminado() {
        return CULMINADO.entidad();
    }
}