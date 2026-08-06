package com.labora.group.sigep.advanced.dominio.modelo;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "norma_legal")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NormaLegal implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_norma_legal")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoNorma")
    private TipoNorma tipoNorma;

    @Column(name = "nroNorma")
    private String nroNorma;

    private String descripcion;

    private String abreviatura;

    @Column(name = "fe_ini")
    private LocalDate fechaInicio;

    @Column(name = "fe_fin")
    private LocalDate fechaFin;

    private String ruta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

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