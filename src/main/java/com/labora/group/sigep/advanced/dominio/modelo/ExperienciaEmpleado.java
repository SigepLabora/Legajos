package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "experiencia_empleado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExperienciaEmpleado implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idExperiencia")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    @Column(name = "tipoEntidad")
    private Integer tipo;

    @Column(name = "nomEntidad")
    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_cargo")
    private Cargo cargo;

    private String area;

    @Column(name = "rutaDoc")
    private String rutaSustento;

    private String observaciones;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idRegimen")
    private RegimenLaboral regimenLaboral;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idCondicion")
    private CondicionLaboral condicionLaboral;

    @Column(name = "f_inicio")
    private LocalDate fechaInicio;

    @Column(name = "f_termino")
    private LocalDate fechaTermino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idNivelLaboral")
    private NivelLaboral nivelLaboral;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idMotivoRetiro")
    private MotivoRetiro motivoRetiro;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    private Boolean migrado;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    @Column(name = "fecha_edicion")
    private LocalDate fechaEdicion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_edicion")
    private Usuario usuarioEdicion;
}
