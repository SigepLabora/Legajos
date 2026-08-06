package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Optional;

@Entity
@Table(name = "legajo")
@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Legajo extends Auditoria implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_legajo_contenido")
    private LegajoContenido legajoContenido;

    @Column(name = "id_legajo_contenido", insertable = false, updatable = false)
    private Integer idLegajoContenido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_alta")
    private Alta alta;

    @Column(name = "id_alta", insertable = false, updatable = false)
    private Integer idAlta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_legajo_tipo_documento")
    private LegajoTipoDocumento legajoTipoDocumento;

    @Column(name = "id_legajo_tipo_documento", insertable = false, updatable = false)
    private Integer idLegajoTipoDocumento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;

    @Column(name = "id_estado", insertable = false, updatable = false)
    private Integer idEstado;

    @Column(name = "nombre_archivo")
    private String nombreArchivo;

    @Column(name = "ruta_archivo")
    private String rutaArchivo;

    @Column(name = "fecha_archivo")
    private LocalDate fechaArchivo;

    public Legajo id(int id) {
        this.id = id;
        return this;
    }

    public Legajo alta(Alta alta) {
        this.alta = alta;
        return this;
    }

    public Legajo alta(Integer id) {
        this.alta = new Alta(id);
        return this;
    }

    public Legajo nombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
        return this;
    }

    public Legajo rutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        return this;
    }

    public Legajo fechaArchivo(LocalDate fechaArchivo) {
        this.fechaArchivo = fechaArchivo;
        return this;
    }

    public String getNumeroIdentidad() {
        return Optional.ofNullable(alta)
                .map(Alta::getNumeroIdentidad)
                .orElse(null);
    }
}