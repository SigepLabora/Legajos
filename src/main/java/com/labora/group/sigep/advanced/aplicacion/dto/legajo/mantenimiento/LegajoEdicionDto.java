package com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class LegajoEdicionDto implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotNull(message = "Ingrese idTipoDocumento")
    @Min(value = 1, message = "Ingrese un valor correcto para idTipoDocumento")
    private Integer idTipoDocumento;
    @NotBlank(message = "Ingrese descripcion")
    private String descripcion;
    @NotNull(message = "Ingrese archivo")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private MultipartFile archivo;
    @NotNull(message = "Ingrese fecha del archivo")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate fechaArchivo;
}