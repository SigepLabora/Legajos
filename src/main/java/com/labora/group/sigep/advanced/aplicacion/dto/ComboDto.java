package com.labora.group.sigep.advanced.aplicacion.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ComboDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String descripcion;
    private String abreviatura;
    private Integer idPadre;

    public ComboDto(Integer id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
        this.abreviatura = descripcion;
    }

    public ComboDto(Integer id, String descripcion, String abreviatura) {
        this.id = id;
        this.descripcion = descripcion;
        this.abreviatura = abreviatura;
    }
}