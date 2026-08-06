package com.labora.group.sigep.advanced.infraestructura.propiedades.rutas;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmpleadoDocumentos {
    private String base;
    private EmpleadoDocumentosAcademicos academicos;
    private EmpleadoDocumentosAsistencia asistencia;
    private EmpleadoDocumentosConocimientos conocimientos;
    private EmpleadoDocumentosExperiencia experiencias;
    private EmpleadoDocumentosFamiliares familiares;
    private EmpleadoDocumentosLaborales laborales;
    private EmpleadoDocumentosPersonales personales;
}