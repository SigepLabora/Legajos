package com.labora.group.sigep.advanced.presentacion.dto.legajo.configuracion;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class LegajoSeccionRq implements Serializable {
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    private Integer id;
    @NotBlank(message = "Ingrese descripcion")
    private String descripcion;
    @NotBlank(message = "Ingrese abreviatura")
    private String abreviatura;
    @NotBlank(message = "Ingrese observaciones")
    private String observaciones;
    @NotNull(message = "Ingrese numeracion")
    @Min(value = 1, message = "Ingrese numeracion a partir de 1")
    private Integer numeracion;
    @NotBlank(message = "Ingrese estado")
    private String estado;
    @NotNull(message = "Ingrese tipo de legajo")
    @Min(value = 1, message = "Ingrese tipo de legajo a partir de 1")
    private Integer tipoLegajo;
}