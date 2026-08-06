package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.constantes.TipoConocimientoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.ConocimientoEmpleado;

import java.util.List;

public interface ConocimientoEmpleadoRepositorio {
    List<ConocimientoEmpleado> listarNoMigradosPorTipo(TipoConocimientoEnum e);

    boolean migradoPorId(Integer id);
}