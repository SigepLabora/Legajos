package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "m_niveleduc")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class NivelEducativo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idNivelEduc")
    private Integer id;

    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    public NivelEducativo(Integer id) {
        this.id = id;
    }
}
