package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_usuario")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    @Column(name = "usuario")
    private String nombre;

    @Column(name = "password")
    private String clave;

    @Column(name = "idRol")
    private Integer idRol;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estado")
    private Estado estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usu_crea")
    private Usuario usuarioCreacion;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    @Column(name = "web")
    private Integer web;

    public Usuario(Integer id) {
        this.id = id;
    }
}