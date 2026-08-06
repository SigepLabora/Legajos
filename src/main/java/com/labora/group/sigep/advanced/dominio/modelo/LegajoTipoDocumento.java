package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Entity
@Table(name = "legajo_tipo_documento")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LegajoTipoDocumento implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    private Integer id;

    private String descripcion;
    private String abreviatura;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    public LegajoTipoDocumento(Integer id) {
        this.id = id;
    }
}