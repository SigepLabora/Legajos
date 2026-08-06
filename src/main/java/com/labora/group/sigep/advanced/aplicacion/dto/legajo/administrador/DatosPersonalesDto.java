package com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DatosPersonalesDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombres;
    private String dni;
    private String estadoCivil;
    private String fechaDeNacimiento;
    private String lugarDeNacimiento;
    private String nacionalidad;
    private List<PeriodoLaboralDto> periodosLaborales;
    private List<SeccionDto> secciones;
}