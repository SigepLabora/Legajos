package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "grupo_sanguineo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GrupoSanguineo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_grupo_sanguineo")
    private Integer id;

    @Column(name = "grupo_sanguineo")
    private String descripcion;
}