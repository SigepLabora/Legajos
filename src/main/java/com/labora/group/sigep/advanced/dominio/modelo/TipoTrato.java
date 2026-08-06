package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "tipoTrato")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoTrato implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idTipoTrato")
    private Integer id;

    private String descripcion;

    @Column(name = "abrev")
    private String abreviatura;

    @Column(name = "estado")
    private String indicadorEstado;
}