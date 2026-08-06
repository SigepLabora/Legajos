package com.labora.group.sigep.advanced.aplicacion.dto.legajo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private EmpleadoDto empleado;
    private String nombre;
    private String clave;
    private String idRol;
    private EstadoDto estado;
    private UsuarioDto usuarioCreacion;
    private LocalDate fechaCreacion;
    private Integer web;
}