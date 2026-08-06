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
public class PeriodoLaboralDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String cargo;
    private String condicionLaboral;
    private String dependencia;
    private String fechaDeIngreso;
    private String fechaDeCese;
    private String regimenLaboral;
    private String tipoDeIngreso;
    private String remuneracion;
}