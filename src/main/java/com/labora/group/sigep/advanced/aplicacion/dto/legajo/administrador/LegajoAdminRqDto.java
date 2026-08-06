package com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador;

import com.labora.group.sigep.advanced.aplicacion.dto.PaginadoDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class LegajoAdminRqDto extends PaginadoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private boolean filtradoPorPeriodo;
    private String datosPersonales;
    private LocalDate desde;
    private LocalDate hasta;
    private Integer idTipoSede;
    private Integer idDependencia;
    private Integer idRegimenLaboral;
    private Integer idCondicionLaboral;
    private Integer idEstadoLegajo;
    private Integer idEstadoEmpleado;
}