package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "regimenLaboral")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegimenLaboral implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idRegimen")
    private Integer id;

    private String descripcion;
    private String abreviatura;

    @Column(name = "tipo_renta")
    private Integer tipoRenta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;
}