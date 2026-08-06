package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "legajo_interfaz")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class LegajoInterfaz implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_legajo_contenido", updatable = false)
    private Integer idLegajoContenido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_legajo_contenido", insertable = false, updatable = false)
    private LegajoContenido legajoContenido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_legajo_tabla")
    private LegajoTabla legajoTabla;

    @Column(name = "id_legajo_tabla", insertable = false, updatable = false)
    private Integer idLegajoTabla;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado_migracion")
    private Estado estadoMigracion;

    @Column(name = "id_estado_migracion", insertable = false, updatable = false)
    private Integer idEstadoMigracion;

    @Column(name = "fecha_inicio_migracion")
    private LocalDateTime fechaInicioMigracion;

    @Column(name = "fecha_fin_migracion")
    private LocalDateTime fechaFinMigracion;

    @Override
    public String toString() {
        return "LegajoInterfaz{" +
                "idLegajoContenido=" + idLegajoContenido +
                ", idLegajoTabla=" + idLegajoTabla +
                '}';
    }
}