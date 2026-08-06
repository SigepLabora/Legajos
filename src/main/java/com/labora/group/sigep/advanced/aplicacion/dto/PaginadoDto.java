package com.labora.group.sigep.advanced.aplicacion.dto;

import com.labora.group.sigep.advanced.dominio.constantes.Constantes;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class PaginadoDto implements Serializable {
    private static final long serialVersionUID = 1L;

    private int paginaActual;
    private int cantidadRegistros;

    public int getDesdePosicion() {
        return paginaActual * getCantidadRegistros();
    }

    public int getCantidadRegistros() {
        if(cantidadRegistros <= 0)
            return Constantes.FILAS_POR_PAGINA;
        return cantidadRegistros;
    }
}