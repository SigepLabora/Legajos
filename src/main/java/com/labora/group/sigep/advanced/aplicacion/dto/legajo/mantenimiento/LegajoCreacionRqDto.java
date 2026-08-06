package com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
public class LegajoCreacionRqDto implements Serializable {
    private static final long serialVersionUID = 1L;

    @NotNull(message = "Ingrese contenido")
    @Min(value = 1, message = "Ingrese un valor correcto para contenido")
    private Integer idContenido;
    @NotNull(message = "Ingrese alta")
    @Min(value = 1, message = "Ingrese un valor correcto para alta")
    private Integer idAlta;
    @NotNull(message = "Ingrese tipo documento")
    @Min(value = 1, message = "Ingrese un valor correcto para tipo documento")
    private Integer idTipoDocumento;
    @JsonIgnore
    private Integer idEstado;
    @NotBlank(message = "Ingrese descripcion")
    private String descripcion;
    @NotNull(message = "Ingrese archivo")
    private MultipartFile archivo;
    @NotNull(message = "Ingrese fecha del archivo")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate fechaArchivo;
    @JsonIgnore
    private String rutaArchivo;
    @JsonIgnore
    private Integer idUsuario;
}