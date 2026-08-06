package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "dependencia_sede")
@IdClass(DependenciaSedePK.class)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DependenciaSede implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_dependencia")
    private Integer idDependencia;

    @Id
    @Column(name = "id_sede")
    private Integer idSede;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_dependencia", insertable = false, updatable = false)
    private Dependencia dependencia;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sede", insertable = false, updatable = false)
    private Sede sede;

    private String telefono;
    private String anexo;
    private String correo;

    @Column(name = "nro_documento")
    private String numeroDocumento;

    @Column(name = "ruta_documento")
    private String rutaDocumento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "fe_c")
    private LocalDate fechaCreacion;

    @Column(name = "fe_u")
    private LocalDate fechaModificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario_u")
    private Usuario usuarioModificacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "id_dependencia_p", referencedColumnName = "id_dependencia"),
            @JoinColumn(name = "id_sede_p", referencedColumnName = "id_sede")
    })
    private DependenciaSede padre;
}