package com.labora.group.sigep.advanced.infraestructura.propiedades;

import com.labora.group.sigep.advanced.dominio.constantes.CarpetaEnum;
import com.labora.group.sigep.advanced.dominio.utilitarios.StringUtil;
import com.labora.group.sigep.advanced.infraestructura.propiedades.rutas.Documentos;
import com.labora.group.sigep.advanced.infraestructura.propiedades.rutas.Empleado;
import com.labora.group.sigep.advanced.infraestructura.propiedades.rutas.Local;
import com.labora.group.sigep.advanced.infraestructura.propiedades.rutas.Servidor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.log4j.Log4j2;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.io.File;

@Setter
@Log4j2
@Configuration
@ConfigurationProperties(prefix = "directorios")
public class RutasVo {
    public static final char SEPARADOR = File.separatorChar;

    private Local local;
    private Servidor servidor;
    private Empleado empleado;

    public DirectorioVo getRutaBajasEmpleado() {
        return getEmpleadoRutaDocumentosLaborales(
                empleado.getDocumentos().getLaborales().getBajas());
    }

    public DirectorioVo getRutaConocimientosEspecializadosEmpleado() {
        return getEmpleadoRutaDocumentosConocimientos(
                empleado.getDocumentos().getConocimientos().getEspecializados());
    }

    public DirectorioVo getRutaConocimientosIdiomasEmpleado() {
        return getEmpleadoRutaDocumentosConocimientos(
                empleado.getDocumentos().getConocimientos().getIdiomas());
    }

    public DirectorioVo getRutaConocimientosOfimaticaEmpleado() {
        return getEmpleadoRutaDocumentosConocimientos(
                empleado.getDocumentos().getConocimientos().getOfimatica());
    }

    public DirectorioVo getRutaConocimientosTecnicosEmpleado() {
        return getEmpleadoRutaDocumentosConocimientos(
                empleado.getDocumentos().getConocimientos().getTecnicos());
    }

    public DirectorioVo getRutaContratosEmpleado() {
        return getEmpleadoRutaDocumentosLaborales(
                empleado.getDocumentos().getLaborales().getContratos());
    }

    public DirectorioVo getRutaDescansosMedicosEmpleado() {
        return getEmpleadoRutaDocumentosAsistencia(
                empleado.getDocumentos().getAsistencia().getDescansosMedicos());
    }

    public DirectorioVo getRutaDesplazamientosEmpleado() {
        return getEmpleadoRutaDocumentosLaborales(
                empleado.getDocumentos().getLaborales().getMovimientos());
    }

    public DirectorioVo getRutaExperienciaEmpleado() {
        return getEmpleadoRutaDocumentosExperiencia();
    }

    public DirectorioVo getRutaFormacionBasicaEmpleado() {
        return getEmpleadoRutaDocumentosAcademicos(
                empleado.getDocumentos().getAcademicos().getFormacionBasica());
    }

    public DirectorioVo getRutaFormacionSuperiorEmpleado() {
        return getEmpleadoRutaDocumentosAcademicos(
                empleado.getDocumentos().getAcademicos().getFormacionSuperior());
    }

    public DirectorioVo getRutaFormacionPosgradoEmpleado() {
        return getEmpleadoRutaDocumentosAcademicos(
                empleado.getDocumentos().getAcademicos().getFormacionPosgrado());
    }

    public DirectorioVo getRutaLicenciasEmpleado() {
        return getEmpleadoRutaDocumentosAsistencia(
                empleado.getDocumentos().getAsistencia().getLicencias());
    }

    public DirectorioVo getRutaRenovacionesEmpleado() {
        return getEmpleadoRutaDocumentosLaborales(
                empleado.getDocumentos().getLaborales().getRenovaciones());
    }

    public DirectorioVo getRutaVacacionesEmpleado() {
        return getEmpleadoRutaDocumentosAsistencia(
                empleado.getDocumentos().getAsistencia().getVacaciones());
    }

    ////////////////////////////////////////////////////
    private StringBuilder getEmpleadoRutaDocumentosBase() {
        StringBuilder ruta = new StringBuilder();
        ruta.append(empleado.getBase());
        ruta.append(SEPARADOR);
        ruta.append(empleado.getDocumentos().getBase());
        ruta.append(SEPARADOR);
        return ruta;
    }

    private DirectorioVo getEmpleadoRutaDocumentosAcademicos(String carpeta) {
        StringBuilder ruta = getEmpleadoRutaDocumentosBase();
        ruta.append(empleado.getDocumentos().getAcademicos().getBase());
        ruta.append(SEPARADOR);
        ruta.append(carpeta);
        ruta.append(SEPARADOR);
        return new DirectorioVo(ruta.toString());
    }

    private DirectorioVo getEmpleadoRutaDocumentosAsistencia(String carpeta) {
        StringBuilder ruta = getEmpleadoRutaDocumentosBase();
        ruta.append(empleado.getDocumentos().getAsistencia().getBase());
        ruta.append(SEPARADOR);
        ruta.append(carpeta);
        ruta.append(SEPARADOR);
        return new DirectorioVo(ruta.toString());
    }

    private DirectorioVo getEmpleadoRutaDocumentosConocimientos(String carpeta) {
        StringBuilder ruta = getEmpleadoRutaDocumentosBase();
        ruta.append(empleado.getDocumentos().getConocimientos().getBase());
        ruta.append(SEPARADOR);

        if(StringUtil.tieneDatos(carpeta)) {
            ruta.append(carpeta);
            ruta.append(SEPARADOR);
        }

        return new DirectorioVo(ruta.toString());
    }

    private DirectorioVo getEmpleadoRutaDocumentosExperiencia() {
        StringBuilder ruta = getEmpleadoRutaDocumentosBase();
        ruta.append(empleado.getDocumentos().getExperiencias().getBase());
        ruta.append(SEPARADOR);
        return new DirectorioVo(ruta.toString());
    }

    private DirectorioVo getEmpleadoRutaDocumentosLaborales(String carpeta) {
        StringBuilder ruta = getEmpleadoRutaDocumentosBase();
        ruta.append(empleado.getDocumentos().getLaborales().getBase());
        ruta.append(SEPARADOR);

        if(StringUtil.tieneDatos(carpeta)) {
            ruta.append(carpeta);
            ruta.append(SEPARADOR);
        }

        return new DirectorioVo(ruta.toString());
    }

    public String getEmpleadoRutaLegajos() {
        return getEmpleadoRutaLegajos(null);
    }

    public String getEmpleadoRutaLegajos(String carpeta) {
        if(StringUtil.tieneDatos(carpeta))
            CarpetaEnum.LEGAJO.ruta(carpeta);
        return  CarpetaEnum.LEGAJO.getValor();
    }

    @RequiredArgsConstructor
    public class DirectorioVo {
        private final String carpeta;

        public String local() {
            return local.getBase() + SEPARADOR + carpeta + SEPARADOR;
        }

        public String servidor() {
            return "" + SEPARADOR + SEPARADOR + servidor.getIp() + SEPARADOR + servidor.getBase() + SEPARADOR + carpeta + SEPARADOR;
        }
    }
}
