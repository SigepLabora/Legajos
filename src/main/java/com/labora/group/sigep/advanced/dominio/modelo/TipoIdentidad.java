package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "tipoIdentidad")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoIdentidad implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idTipoIdentidad")
    private Integer id;

    @Column(name = "longitud_min")
    private Integer longitudMin;

    @Column(name = "longitud_max")
    private Integer longitudMax;

    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estado")
    private Estado estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usu_crea")
    private Usuario usuarioCreacion;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    @Column(name = "codTipoDoc")
    private String codigoPlame;

    @Column(name = "codigo_airhsp")
    private String codigoAirhsp;
}