package com.labora.group.sigep.advanced.presentacion.dto.legajo.interfaz;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class LegajoInterfazRqDto implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotNull(message = "Ingrese id")
    @Min(value = 1, message = "Ingrese un id válido")
    private Integer id;

    @NotBlank(message = "Ingrese interfaz")
    private String interfaz;
}