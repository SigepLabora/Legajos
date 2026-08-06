package com.labora.group.sigep.advanced.dominio.modelo;

import java.io.Serializable;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "sector")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Sector implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name = "idSector")
	private Long id;

	@Column(name = "codSector")
	private String codigo;
	private String descripcion;

	@Basic
	@ManyToOne
	@JoinColumn(name = "id_estado")
	private Estado estado;
}