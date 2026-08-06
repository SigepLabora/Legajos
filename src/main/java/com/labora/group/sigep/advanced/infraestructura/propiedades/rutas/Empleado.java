package com.labora.group.sigep.advanced.infraestructura.propiedades.rutas;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Empleado {
    private String base;
    private EmpleadoDocumentos documentos;
    private EmpleadoLegajos legajos;
}