package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoInterfazMantenimientoServicio;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoInterfaz;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoInterfazRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LegajoInterfazMantenimientoServicioImpl implements LegajoInterfazMantenimientoServicio {
    private final LegajoInterfazRepositorio repositorio;

    @Override
    public List<LegajoInterfaz> listar() {
        return repositorio.listarCompleto();
    }

    @Override
    public Optional<LegajoInterfaz> guardar(LegajoInterfaz modelo) {
        return repositorio.guardar(modelo)
                .map(LegajoInterfaz::getIdLegajoContenido)
                .flatMap(repositorio::buscarPorIdCompleto);
    }

    @Override
    public Optional<LegajoInterfaz> buscarPorId(Integer id) {
        return repositorio.buscarPorId(id);
    }

    @Override
    public Optional<LegajoInterfaz> buscarPorDescripcion(String descripcion) {
        return repositorio.buscarPorDescripcion(descripcion);
    }

    @Override
    public void eliminarPorId(Integer id) {
        repositorio.eliminarPorId(id);
    }
}