package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "legajo_contenido")
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class LegajoContenido extends Auditoria implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String numeracion;
    private String descripcion;
    private String abreviatura;
    private String observaciones;

    @Column(name = "por_entidad")
    private Boolean porEntidad;
    private Boolean obligatorio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_legajo_seccion")
    private LegajoSeccion legajoSeccion;

    @Column(name = "id_legajo_seccion", insertable = false, updatable = false)
    private Integer idLegajoSeccion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_padre")
    private LegajoContenido padre;

    @Column(name = "id_padre", insertable = false, updatable = false)
    private Integer idPadre;

    public LegajoContenido(Integer id) {
        this.id = id;
    }
}