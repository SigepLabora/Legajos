package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "tipoNorma")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TipoNorma implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idTipoNorma")
    private Integer id;

    @Column(name = "tipo")
    private String descripcion;

    @Column(name = "estado")
    private String estado;
}