package com.labora.group.sigep.advanced.aplicacion.servicio.legajo.migracion;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.migracion.MigracionTransaccionServicio;
import com.labora.group.sigep.advanced.dominio.modelo.Legajo;
import com.labora.group.sigep.advanced.dominio.repositorio.FormacionSuperiorEmpleadoRepositorio;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service("migracionFormacionSuperiorEmpleadoTransaccion")
@RequiredArgsConstructor
public class FormacionSuperiorEmpleadoTransaccionServicioImpl implements
        MigracionTransaccionServicio {
    private final LegajoRepositorio legajoRepositorio;
    private final FormacionSuperiorEmpleadoRepositorio formacionRepositorio;

    @Override
    @Transactional
    public void migrar(Legajo legajo, Integer id) {
        legajoRepositorio.crear(legajo);
        formacionRepositorio.migradoPorId(id);
    }
}