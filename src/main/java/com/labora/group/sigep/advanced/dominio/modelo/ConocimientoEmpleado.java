package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "conocimiento_empleado")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ConocimientoEmpleado implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idConocim")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    @Column(name = "id_empleado", insertable = false, updatable = false)
    private Integer idEmpleado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idListaCurso")
    private Curso curso;

    @Column(name = "idListaCurso", insertable = false, updatable = false)
    private Integer idCurso;

    @Column(name = "rutaConocim")
    private String rutaSustento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_centro_estudio")
    private CentroEstudios centroEstudios;

    @Column(name = "id_centro_estudio", insertable = false, updatable = false)
    private Integer idCentroEstudios;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nivel_conocimiento")
    private NivelConocimientos nivelConocimientos;

    @Column(name = "id_nivel_conocimiento", insertable = false, updatable = false)
    private Integer idNivelConocimientos;

    @Column(name = "fe_registro")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    private Boolean completo;
    private Integer horas;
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

    public ConocimientoEmpleado(Integer id) {
        this.id = id;
    }

    @PrePersist
    protected void alCrear() {
        this.fechaCreacion = LocalDate.now();
    }

    @PreUpdate
    protected void alEditar() {
        this.fechaEdicion = LocalDate.now();
    }
}
