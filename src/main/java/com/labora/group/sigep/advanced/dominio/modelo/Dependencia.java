package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "dependencia")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Dependencia implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_dependencia")
    private Integer id;

    @Column(name = "dependencia")
    private String descripcion;

    private String abreviatura;
    private Boolean estructurada;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_dependencia")
    private TipoDependencia tipoDependencia;

    @Column(name = "id_tipo_dependencia", insertable = false, updatable = false)
    private Integer idTipoDependencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_organo")
    private TipoOrgano tipoOrgano;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidad_ejecutora")
    private UnidadEjecutora unidadEjecutora;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    @Column(name = "fe_u")
    private LocalDate fechaModificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_u")
    private Usuario usuarioModificacion;
}