package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "clase_incidencia")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClaseIncidencia implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idClaseIncidencia")
    private Integer id;

    @Column(name = "clase_incidencia")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @Column(name = "fec_reg")
    private LocalDate fechaCreacion;
}