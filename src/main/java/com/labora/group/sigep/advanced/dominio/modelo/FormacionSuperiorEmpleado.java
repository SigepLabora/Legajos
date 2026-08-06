package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.proxy.HibernateProxy;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "formacion_superior_empleado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FormacionSuperiorEmpleado implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nivel_educativo")
    private NivelEducativo nivelEducativo;

    @Column(name = "id_nivel_educativo", insertable = false, updatable = false)
    private Integer idNivelEducativo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_grado_estudio")
    private GradoEstudios gradoEstudios;

    @Column(name = "id_grado_estudio", insertable = false, updatable = false)
    private Integer idGradoEstudios;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_centro_estudios")
    private CentroEstudios centroEstudios;

    @Column(name = "id_centro_estudios", insertable = false, updatable = false)
    private Integer idCentroEstudios;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_carrera")
    private Carrera carrera;

    @Column(name = "id_carrera", insertable = false, updatable = false)
    private Integer idCarrera;

    private Boolean habilitado;
    private Boolean seleccionado;

    @Column(name = "ruta_sustento")
    private String rutaSustento;

    @Column(name = "fecha_inicio")
    private LocalDate fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDate fechaFin;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;

    @Column(name = "id_empleado", insertable = false, updatable = false)
    private Integer idEmpleado;

    private Boolean migrado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_creacion")
    private Usuario usuarioCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_edicion")
    private Usuario usuarioEdicion;

    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    @Column(name = "fecha_edicion")
    private LocalDate fechaEdicion;

    @PostLoad
    public void cargar() {
        if(idNivelEducativo != null
                && (nivelEducativo == null
                || nivelEducativo instanceof HibernateProxy))
            nivelEducativo = new NivelEducativo(idNivelEducativo);

        if(idGradoEstudios != null
                && (gradoEstudios == null
                || gradoEstudios instanceof HibernateProxy))
            gradoEstudios = new GradoEstudios(idGradoEstudios);

        if(idCentroEstudios != null
                && (centroEstudios == null
                || centroEstudios instanceof HibernateProxy))
            centroEstudios = new CentroEstudios(idCentroEstudios);

        if(idCarrera != null
                && (carrera == null
                || carrera instanceof HibernateProxy))
            carrera = new Carrera(idCarrera);

        if(idEstado != null
                && (estado == null || estado instanceof HibernateProxy))
            estado = new Estado(idEstado);

        if(idEmpleado != null
                && (empleado == null || empleado instanceof HibernateProxy))
            empleado = new Empleado(idEmpleado);
    }
}
