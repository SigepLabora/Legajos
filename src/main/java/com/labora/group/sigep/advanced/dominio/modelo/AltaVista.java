package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "alta_vista")
@IdClass(AltaVistaPK.class)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AltaVista implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_empleado")
    private Integer idEmpleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado", insertable = false, updatable = false)
    private Empleado empleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_alta")
    private Alta alta;
}