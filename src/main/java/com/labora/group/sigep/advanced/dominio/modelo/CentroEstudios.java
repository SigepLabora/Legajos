package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "m_centroestudio")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CentroEstudios implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCentroEstudio")
    private Integer id;

    private String descripcion;
    private String tipo;
    private String direccion;
    private String representante;
    private String cargo;

    @Column(name = "nroDocumento")
    private String numeroDocumento;

    @Column(name = "RUC")
    private String ruc;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDistrito")
    private Distrito distrito;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    public CentroEstudios(Integer id) {
        this.id = id;
    }
}
