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
@Table(name = "alta_renovacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AltaRenovacion implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_alta_renovacion")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_alta")
    private Alta alta;
    
    @Column(name = "id_alta", insertable = false, updatable = false)
    private Integer idAlta;

    @Column(name = "cod_Renova")
    private String codigo;

    @Column(name = "fe_suscripcion")
    private LocalDate fechaSuscripcion;
    @Column(name = "fe_inicio")
    private LocalDate fechaInicio;
    @Column(name = "fe_termino")
    private LocalDate fechaTermino;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @Column(name = "ruta_renova")
    private String rutaSustento;

    private Boolean migrado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoML")
    private TipoMovimientoLaboral tipoRenovacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado_publicacion")
    private Estado estadoPublicacion;

    @Column(name = "codigo_publicacion")
    private String codigoPublicacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado_firma")
    private Estado estadoFirma;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado_adenda")
    private Estado estadoAdenda;

    @Column(name = "ruta_adenda_firmada")
    private String rutaSustentoFirmado;

    @PostLoad
    public void cargar() {
        if(idEstado != null
                && (estado == null || estado instanceof HibernateProxy))
            estado = new Estado(idEstado);
    }
}
