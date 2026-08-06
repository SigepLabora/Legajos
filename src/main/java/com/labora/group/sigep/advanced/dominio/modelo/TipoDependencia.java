package com.labora.group.sigep.advanced.dominio.modelo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.io.Serializable;

@Entity
@Table(name = "tipo_dependencia")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TipoDependencia implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id_tipo_dependencia")
    private Integer id;

    @Column(name = "tipo_dependencia")
    private String descripcion;
    private String abreviatura;
}