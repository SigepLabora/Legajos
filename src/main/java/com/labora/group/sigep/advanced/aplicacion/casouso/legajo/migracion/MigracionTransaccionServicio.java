package com.labora.group.sigep.advanced.aplicacion.casouso.legajo.migracion;

import com.labora.group.sigep.advanced.dominio.modelo.Legajo;

public interface MigracionTransaccionServicio {
    void migrar(Legajo legajo, Integer id);
}