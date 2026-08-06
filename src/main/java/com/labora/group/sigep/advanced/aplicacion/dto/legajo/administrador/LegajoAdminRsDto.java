package com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegajoAdminRsDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private int idEmpleado;
    private String nombres;
    private String numeroIdentidad;
    private String cargo;
    private String dependencia;
    private String fechaIngreso;
    private String regimenLaboral;
    private String tipoIngreso;
    private String condicionLaboral;
    private String estadoLegajo;
}