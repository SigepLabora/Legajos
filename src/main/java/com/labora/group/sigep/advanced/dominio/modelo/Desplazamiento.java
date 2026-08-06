package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "desplazamiento")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Desplazamiento implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_desplazamiento")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_alta")
    private Alta alta;

    @Column(name = "rutaInformeP")
    private String rutaInformePersonal;

    @Column(name = "nroInformeP")
    private String numeroInformePersonal;

    @Column(name = "fe_InformeP")
    private LocalDate fechaInformePersonal;

    private Boolean migrado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    public Desplazamiento(Integer id) {
        this.id = id;
    }
}
