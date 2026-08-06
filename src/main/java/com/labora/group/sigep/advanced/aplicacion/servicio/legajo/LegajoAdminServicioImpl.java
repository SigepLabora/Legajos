package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoAdminServicio;
import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.*;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.constantes.LegajoTipoEnum;
import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import com.labora.group.sigep.advanced.aplicacion.excepciones.EmpleadoNoExisteExcepcion;
import com.labora.group.sigep.advanced.dominio.modelo.*;
import com.labora.group.sigep.advanced.dominio.repositorio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.toList;
import static com.labora.group.sigep.advanced.dominio.utilitarios.LocalDateUtil.enDMYSlash;
import static com.labora.group.sigep.advanced.dominio.utilitarios.StringUtil.enDosDecimalesPorMiles;

@Service
@RequiredArgsConstructor
@Transactional
public class LegajoAdminServicioImpl implements LegajoAdminServicio {
    private static final String VALOR_DE_REEMPLAZO = "-";

    private final AltaRepositorio repositorio;
    private final EmpleadoRepositorio empleadoRepositorio;
    private final LegajoSeccionRepositorio legajoSeccionRepositorio;
    private final LegajoContenidoRepositorio legajoContenidoRepositorio;
    private final LegajoRepositorio legajoRepositorio;

    @Override
    @Transactional(readOnly = true)
    public int contar(LegajoAdminRqDto rq) {
        return repositorio.contarAdministrador(rq);
    }

    @Override
    @Transactional(readOnly = true)
    public List<LegajoAdminRsDto> listar(LegajoAdminRqDto rq) {
        return repositorio.listarAdministrador(rq)
                .stream()
                .map(this::enDto)
                .collect(toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DatosPersonalesDto> obtenerDatosPersonalesPorIdEmpleado(
            int idEmpleado) {
        var empleado = empleadoRepositorio.buscarCompletoPorId(idEmpleado);
        if(empleado.isEmpty())
            throw new EmpleadoNoExisteExcepcion();

        var altas = repositorio.listarPorIdEmpleadoOrdenadoMasRecientes(
                idEmpleado);
        if(altas.isEmpty())
            return Optional.empty();

        var idEstado = EstadoEnum.VIGENTE.id();
        var idTipoLegajo = LegajoTipoEnum.PERSONAL.id();
        var secciones = legajoSeccionRepositorio.listarPorIdEstadoEIdLegajoTipo(
                idEstado, idTipoLegajo);

        final var periodosLaborales = altas.stream()
                .map(x -> PeriodoLaboralDto.builder()
                        .id(x.getId())
                        .cargo(x.getCargo().getDescripcion())
                        .condicionLaboral(x.getCondicionLaboral().getDescripcion())
                        .dependencia(x.getDependencia().getAbreviatura())
                        .fechaDeIngreso(enDMYSlash(x.getFechaIngreso()))
                        .fechaDeCese(enDMYSlash(x.getFechaCese()))
                        .regimenLaboral(x.getRegimenLaboral().getAbreviatura())
                        .tipoDeIngreso(x.getTipoIngreso().getAbreviatura())
                        .remuneracion(enDosDecimalesPorMiles(x.getRemuneracion()))
                        .build())
                .toList();

        return Optional.of(DatosPersonalesDto.builder()
                .nombres(empleado
                        .map(Empleado::getApellidosNombres)
                        .orElse(VALOR_DE_REEMPLAZO))
                .dni(empleado
                        .map(Empleado::getNumeroIdentidad)
                        .orElse(VALOR_DE_REEMPLAZO))
                .estadoCivil(empleado
                        .map(Empleado::getEstadoCivil)
                        .map(EstadoCivil::getDescripcion)
                        .orElse(VALOR_DE_REEMPLAZO))
                .fechaDeNacimiento(enDMYSlash(
                        empleado.map(Empleado::getFecha_nacimiento)
                                .orElse(null)))
                .lugarDeNacimiento(empleado
                        .map(Empleado::getDistritoNacimiento)
                        .map(Distrito::getDescripcion)
                        .orElse(VALOR_DE_REEMPLAZO))
                .nacionalidad(empleado
                        .map(Empleado::getPaisNacimiento)
                        .map(Pais::getNacionalidad)
                        .orElse(VALOR_DE_REEMPLAZO))
                .periodosLaborales(periodosLaborales)
                .secciones(secciones
                        .stream()
                        .map(this::enDto)
                        .collect(toList()))
                .build());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContenidoSeccionDto> obtenerContenidoYLegajosPorIdSeccionEIdAlta(
            int idSeccion, int idAlta) {
        var estado = EstadoEnum.VIGENTE.id();
        var contenidos = legajoContenidoRepositorio
                .listarPorEstadoEIdLegajoSeccion(estado, idSeccion);
        if(contenidos.isEmpty())
            return List.of();

        var legajosBD = legajoRepositorio.listarPorIdSeccionEIdAlta(
                idSeccion, idAlta);
        var legajosPorIdContenido = legajosBD.stream()
                .collect(groupingBy(x -> x.getLegajoContenido().getId()));

        return contenidos.stream()
                .map(this::enDto)
                .map(contenido -> {
                    int idContenido = contenido.getId();
                    if(legajosPorIdContenido.containsKey(idContenido))
                        contenido.setLegajos(legajosPorIdContenido.get(idContenido)
                                .stream()
                                .map(this::enDto)
                                .collect(toList()));
                    return contenido;
                }).collect(toList());
    }


    private LegajoAdminRsDto enDto(Alta entidad) {
        return LegajoAdminRsDto.builder()
                .idEmpleado(entidad.getEmpleado().getId())
                .nombres(entidad.getEmpleado().getApellidosNombres())
                .numeroIdentidad(entidad.getEmpleado().getNumeroIdentidad())
                .cargo(entidad.getCargo().getDescripcion())
                .dependencia(entidad.getDependencia().getAbreviatura())
                .fechaIngreso(enDMYSlash(entidad.getFechaIngreso()))
                .regimenLaboral(entidad.getRegimenLaboral().getAbreviatura())
                .tipoIngreso(entidad.getTipoIngreso().getAbreviatura())
                .condicionLaboral(entidad.getCondicionLaboral().getDescripcion())
                .estadoLegajo("---------")
                .build();
    }

    private SeccionDto enDto(LegajoSeccion seccion) {
        return SeccionDto.builder()
                .id(seccion.getId())
                .descripcion(seccion.getDescripcion())
                .abreviatura(seccion.getAbreviatura())
                .numeracion(seccion.getNumeracion())
                .observaciones(seccion.getObservaciones())
                .build();
    }

    private ContenidoSeccionDto enDto(LegajoContenido contenido) {
        return ContenidoSeccionDto.builder()
                .id(contenido.getId())
                .descripcion(contenido.getDescripcion())
                .numeracion(contenido.getNumeracion())
                .build();
    }

    private LegajoDto enDto(Legajo legajo) {
        var tipoDocumento = Optional.ofNullable(legajo.getLegajoTipoDocumento())
                .map(x -> new ComboDto(x.getId(), x.getDescripcion(), x.getAbreviatura()))
                .orElse(new ComboDto());

        return LegajoDto.builder()
                .id(legajo.getId())
                .numeroIdentidad(legajo.getAlta().getEmpleado().getNumeroIdentidad())
                .nombreArchivo(legajo.getNombreArchivo())
                .rutaArchivo(legajo.getRutaArchivo())
                .fechaArchivo(enDMYSlash(legajo.getFechaArchivo()))
                .fechaCreacion(enDMYSlash(legajo.getFechaCreacion()))
                .fechaEdicion(enDMYSlash(legajo.getFechaEdicion()))
                .tipoDocumento(tipoDocumento)
                .build();
    }
}