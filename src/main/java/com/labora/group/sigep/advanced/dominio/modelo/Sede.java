package com.labora.group.sigep.advanced.dominio.modelo;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sede")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Sede implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_sede")
    private Integer id;

    @Column(name = "sede")
    private String descripcion;

    private String abreviatura;
    private String direccion;
    private String telefono;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tipo_sede")
    private TipoSede tipoSede;

    @Column(name = "id_tipo_sede", insertable = false, updatable = false)
    private Integer idTipoSede;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDistrito")
    private Distrito distrito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_unidad_ejecutora")
    private UnidadEjecutora unidadEjecutora;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    @Column(name = "fe_u")
    private LocalDate fechaModificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_u")
    private Usuario usuarioModificacion;
}