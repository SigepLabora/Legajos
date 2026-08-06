package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "tipoMoLaboral")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TipoMovimientoLaboral implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idTipoML")
    private Integer id;

    private String descripcion;

    @Column(name = "abrev")
    private String abreviatura;

    @Column(name = "liberaPlza")
    private String liberaPlza;

    @Column(name = "liberaMeta")
    private String liberaMeta;

    @Column(name = "fe_fin_obliga")
    private String fechaFinObligatoria;

    @Column(name = "diasRecep")
    private String diasRecepcion;

    @Column(name = "ant_des")
    private Character antesODespues;

    @Column(name = "tipodia1")
    private String tipoDia;

    @Column(name = "diasMax")
    private String diasMax;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idRegimen")
    private RegimenLaboral regimenLaboral;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClaseDesplaz")
    private ClaseDesplazamiento claseDesplazamiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClaseIncidencia")
    private ClaseIncidencia claseIncidencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_norma_legal")
    private NormaLegal normaLegal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "us_crea")
    private Usuario usuarioCreacion;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;
}