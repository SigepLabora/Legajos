package com.labora.group.sigep.advanced.aplicacion.dto.legajo;

import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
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
public class EmpleadoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private ComboDto tipoIdentidad;

    private String numeroIdentidad;
    private String codigoLegajo;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombre;
    private ComboDto sexo;
    private ComboDto tipoTrato;
    private ComboDto grupoSanguineo;
    private String rutaFoto;
    private LocalDate fecha_nacimiento;
    private LocalDate fecha_muerte;
    private ComboDto estadoCivil;
    private ComboDto distritoNacimiento;
    private ComboDto paisNacimiento;
    private EstadoDto estado;
    private UsuarioDto usuarioCreacion;
    private LocalDate fechaCreacion;
}