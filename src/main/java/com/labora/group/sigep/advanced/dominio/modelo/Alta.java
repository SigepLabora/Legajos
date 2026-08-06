package com.labora.group.sigep.advanced.dominio.modelo;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Optional;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "alta")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alta implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_alta")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cargo")
    private Cargo cargo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idRegimen")
    private RegimenLaboral regimenLaboral;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCondicion")
    private CondicionLaboral condicionLaboral;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_dependencia")
    private Dependencia dependencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sede")
    private Sede sede;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoML")
    private TipoMovimientoLaboral tipoIngreso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @Column(name = "fe_ingreso")
    private LocalDate fechaIngreso;

    @Column(name = "fe_baja")
    private LocalDate fechaCese;

    @Column(name = "importe")
    private Double remuneracion;

    private Boolean migrado;

    @Column(name = "migrado_baja")
    private Boolean migradoBaja;

    @Column(name = "cod_Contrato")
    private String codigoContrato;

    @Column(name = "rutaContrato")
    private String rutaContrato;

    @Column(name = "nroDocum")
    private String numeroDocumentoIngreso;

    @Column(name = "rutaSustento")
    private String rutaDocumentoIngreso;

    @Column(name = "fe_sustento")
    private LocalDate fechaDocumentoIngreso;

    @Column(name = "nroDocum_Baja")
    private String numeroDocumentoBaja;

    @Column(name = "rutaSustento_Baja")
    private String rutaDocumentoBaja;

    @Column(name = "fe_sustento_Baja")
    private LocalDate fechaDocumentoBaja;

    public Alta(Integer id) {
        this.id = id;
    }

    public String getNumeroIdentidad() {
        return Optional.ofNullable(empleado)
                .map(Empleado::getNumeroIdentidad)
                .orElse(null);
    }
}