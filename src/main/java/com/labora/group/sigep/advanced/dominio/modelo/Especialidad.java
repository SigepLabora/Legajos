package com.labora.group.sigep.advanced.dominio.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "m_especialidad")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Especialidad implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "idEspecialidad")
    private Integer id;
    
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado")
    private Estado estado;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario")
    private Usuario usuarioCreacion;
    
    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;
}
