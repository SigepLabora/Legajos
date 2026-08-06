package com.labora.group.sigep.advanced.aplicacion.servicio.legajo.migracion;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.migracion.MigracionTransaccionServicio;
import com.labora.group.sigep.advanced.dominio.modelo.Legajo;
import com.labora.group.sigep.advanced.dominio.repositorio.AltaRenovacionRepositorio;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service("migracionAltaRenovacionTransaccion")
@RequiredArgsConstructor
public class AltaRenovacionTransaccionServicioImpl implements
        MigracionTransaccionServicio {
    private final LegajoRepositorio legajoRepositorio;
    private final AltaRenovacionRepositorio altaRepositorio;

    @Override
    public void migrar(Legajo legajo, Integer id) {
        legajoRepositorio.crear(legajo);
        altaRepositorio.migradoPorId(id);
    }
}