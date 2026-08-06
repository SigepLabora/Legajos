package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.LegajoAdminRqDto;
import com.labora.group.sigep.advanced.dominio.modelo.Alta;

import java.util.List;

public interface AltaRepositorio {
    Integer contarAdministrador(LegajoAdminRqDto rq);

    List<Alta> listarAdministrador(LegajoAdminRqDto rq);

    List<Alta> listarPorIdEmpleadoOrdenadoMasRecientes(Integer idEmpleado);

    List<Alta> listarContratosNoMigrados();

    List<Alta> listarBajasNoMigradas();

    boolean contratoMigradoPorId(Integer id);

    boolean bajaMigradaPorId(Integer id);
}