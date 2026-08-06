package com.labora.group.sigep.advanced.presentacion.dto.legajo.configuracion;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class LegajoTipoRq implements Serializable {
    private static final long serialVersionUID = 1L;

    @JsonIgnore
    private Integer id;
    @NotBlank(message = "Ingrese descripcion")
    private String descripcion;
    @NotBlank(message = "Ingrese abreviatura")
    private String abreviatura;
    @NotBlank(message = "Ingrese estado")
    private String estado;
}