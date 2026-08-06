package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "tipo_incidencia")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TipoIncidencia implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idTipoIncidencia")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idClaseIncidencia")
    private ClaseIncidencia claseIncidencia;

    @Column(name = "tipo_incidencia")
    private String descripcion;
    private String abreviatura;
    private String goce;

    @Column(name = "dia_hora")
    private String diaHora;

    @Column(name = "ver_web_emp")
    private Boolean verWebEmpleado;

    @Column(name = "dias_max")
    private Integer diasMaximos;

    @Column(name = "dias_min")
    private Integer diasMinimos;

    @Column(name = "dias_recep")
    private Integer diasRecepcion;

    @Column(name = "horas_max")
    private Integer horasMaximas;

    @Column(name = "frac_hora_max")
    private Integer horasMaximasFraccion;

    @Column(name = "frac_hora_min")
    private Integer horasMinimasFraccion;

    @Column(name = "frac_dia_max_habil")
    private Integer diasMaximosHabilesFraccion;

    @Column(name = "frac_dia_min_habil")
    private Integer diasMinimosHabilesFraccion;

    @Column(name = "frac_max_habil_anual")
    private Integer diasMaximosAnualesHabilesFraccion;

    @Column(name = "frac_dia_max_calen")
    private Integer diasMaximosCalendarioFraccion;

    @Column(name = "tipo_dia_incidencia")
    private String tipoDiaIncidencia;

    @Column(name = "tipo_dia_recep")
    private String tipoDiaRecepcion;

    @Column(name = "antes_desp")
    private String antesDespues;

    @Column(name = "libera_meta")
    private String liberaMeta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_norma_legal")
    private NormaLegal normaLegal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoIncidenciaP")
    private TipoIncidencia padre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @Column(name = "fec_reg")
    private LocalDate fechaCreacion;

    public TipoIncidencia(Integer id) {
        this.id = id;
    }
}
