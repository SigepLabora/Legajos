package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "pliego")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Pliego implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idPliego")
    private Integer id;

    @Column(name = "codPliego")
    private String codigo;
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idSector")
    private Sector sector;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;
}