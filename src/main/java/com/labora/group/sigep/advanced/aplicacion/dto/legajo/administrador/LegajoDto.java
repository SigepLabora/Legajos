package com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador;

import com.labora.group.sigep.advanced.aplicacion.dto.ComboDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LegajoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String numeroIdentidad;
    private String nombreArchivo;
    private String rutaArchivo;
    private String fechaArchivo;
    private String fechaCreacion;
    private String fechaEdicion;
    private ComboDto tipoDocumento;
}