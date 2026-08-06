package com.labora.group.sigep.advanced.dominio.modelo;

import java.io.Serializable;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "unidad_ejecutora")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UnidadEjecutora implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "id_unidad_ejecutora")
	private Integer id;
	private String codigo;

	@Column(name = "unidad_ejecutora")
	private String descripcion;

	@Basic
	@ManyToOne
	@JoinColumn(name = "idPliego")
	private Pliego pliego;

	@Column(name = "sec_ejec")
	private String secEjec;
	private String ruc;

	@Basic
	@ManyToOne
	@JoinColumn(name = "idDistrito")
	private Distrito distrito;

	private String direccion;
	private String telefono;

	@Basic
	@ManyToOne
	@JoinColumn(name = "id_estado")
	private Estado estado;
}