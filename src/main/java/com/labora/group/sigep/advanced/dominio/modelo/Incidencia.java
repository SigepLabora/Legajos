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
@Table(name = "incidencia")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Incidencia implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idIncidencia")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_alta")
    private Alta alta;

    @Column(name = "id_alta", insertable = false, updatable = false)
    private Integer idAlta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoIncidencia")
    private TipoIncidencia tipoIncidencia;

    @Column(name = "idTipoIncidencia", insertable = false, updatable = false)
    private Integer idTipoIncidencia;

    private Integer dias;
    private String goce;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @Column(name = "fec_ini")
    private LocalDate fechaInicio;

    @Column(name = "fec_fin")
    private LocalDate fechaFin;

    private Boolean migrado;

    @Column(name = "ruta_recep")
    private String rutaSustentoRecepcion;

    public Incidencia(Integer id) {
        this.id = id;
    }

    @PostLoad
    public void cargar() {
        if(idAlta != null && (alta == null || alta instanceof HibernateProxy))
            alta = new Alta(idAlta);

        if(idEstado != null && (estado == null || estado instanceof HibernateProxy))
            estado = new Estado(idEstado);

        if(idTipoIncidencia != null
                && (tipoIncidencia == null
                || tipoIncidencia instanceof HibernateProxy))
            tipoIncidencia = new TipoIncidencia(idTipoIncidencia);
    }
}
