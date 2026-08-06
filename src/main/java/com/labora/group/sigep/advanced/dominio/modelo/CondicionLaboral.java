package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "condLaboral")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CondicionLaboral implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idCondicion")
    private Integer id;

    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idRegimen")
    private RegimenLaboral regimenLaboral;

    @Column(name = "idRegimen", insertable = false, updatable = false)
    private Integer idRegimenLaboral;

    @Column(name = "permiteConf")
    private String permiteConfianza;

    @Column(name = "tiene_f_termino")
    private String tieneFechaTermino;

    @Column(name = "plantilla_contrato")
    private String plantillaContrato;

    @Column(name = "plantilla_confianza")
    private String plantillaConfianza;

    @Column(name = "plantilla_renovacion")
    private String plantillaRenovacion;

    @Column(name = "plantilla_renovacion_v")
    private String plantillaRenovacionVariable;

    @Column(name = "plantilla_renovacion_t")
    private String plantillaRenovacionTecnica;

    @Column(name = "tipo_condicion")
    private Integer tipoCondicion;

    private Boolean renovable;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_registro_airhsp")
    private TipoRegistroAirhsp tipoRegistroAirhsp;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;
}