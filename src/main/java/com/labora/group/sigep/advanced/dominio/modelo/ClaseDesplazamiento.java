package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "claseDesplaz")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClaseDesplazamiento implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idClaseDesplaz")
    private Integer id;

    @Column(name = "nombreClase")
    private String descripcion;

    @Column(name = "indicadorMov")
    private String indicador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;
}