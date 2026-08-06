package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "distrito")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Distrito implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDistrito")
    private Integer id;

    @Column(name = "distrito")
    private String descripcion;

    @Column(name = "codUbigeo")
    private String codigoUbigeo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idProvincia")
    private Provincia provincia;
}
