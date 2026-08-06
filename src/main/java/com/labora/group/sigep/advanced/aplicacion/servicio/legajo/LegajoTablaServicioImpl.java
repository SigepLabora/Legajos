package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoTablaServicio;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTabla;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoTablaRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LegajoTablaServicioImpl implements LegajoTablaServicio {
    private final LegajoTablaRepositorio repositorio;

    @Override
    public List<LegajoTabla> listarVigentes() {
        return repositorio.listarByIdEstado(EstadoEnum.VIGENTE.id());
    }

    @Override
    public Optional<LegajoTabla> buscarPorDescripcion(String descripcion) {
        return repositorio.buscarPorDescripcion(descripcion);
    }
}