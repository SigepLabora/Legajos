package com.labora.group.sigep.advanced.dominio.modelo;

import com.labora.group.sigep.advanced.dominio.utilitarios.StringUtil;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "empleado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empleado")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoIdentidad")
    private TipoIdentidad tipoIdentidad;

    @Column(name = "nroDocum")
    private String numeroIdentidad;

    @Column(name = "cod_legajo")
    private String codigoLegajo;

    @Column(name = "apellido_p")
    private String apellidoPaterno;

    @Column(name = "apellido_m")
    private String apellidoMaterno;

    private String nombre;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sexo")
    private Sexo sexo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idTipoTrato")
    private TipoTrato tipoTrato;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_grupo_sanguineo")
    private GrupoSanguineo grupoSanguineo;

    @Column(name = "fotoRuta")
    private String rutaFoto;

    @Column(name = "f_nacimiento")
    private LocalDate fecha_nacimiento;

    @Column(name = "f_deceso")
    private LocalDate fecha_muerte;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estado_civil")
    private EstadoCivil estadoCivil;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idDistritoNac")
    private Distrito distritoNacimiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nacionalidad")
    private Pais paisNacimiento;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estado")
    private Estado estado;

    @Column(name = "estado", insertable = false, updatable = false)
    private Integer idEstado;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usu_crea")
    private Usuario usuarioCreacion;

    @Column(name = "fe_crea")
    private LocalDate fechaCreacion;

    @OneToMany(mappedBy = "empleado")
    private List<Alta> altas;

    public Empleado(Integer id) {
        this.id = id;
    }

    public String getApellidosNombres() {
        List<String> datos = Arrays.asList(apellidoPaterno, apellidoMaterno, nombre);
        if(datos.isEmpty())
            return "";
        return datos.stream().filter(StringUtil::tieneDatosTrim).map(String::trim).collect(Collectors.joining(" "));
    }
}