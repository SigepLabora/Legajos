package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoTipoServicio;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoTipo;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoTipoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LegajoTipoServicioImpl implements LegajoTipoServicio {
    private final LegajoTipoRepositorio repositorio;

    @Override
    public Optional<LegajoTipo> crear(LegajoTipo entidad) {
        return repositorio.crear(entidad);
    }

    @Override
    public Optional<LegajoTipo> editar(LegajoTipo entidad) {
        return repositorio.editar(entidad);
    }

    @Override
    @Transactional
    public void eliminarPorId(Integer id) {
        var bd = repositorio.buscarPorId(id).orElseThrow();
        bd.setEstado(EstadoEnum.ELIMINADO.entidad());
    }

    @Override
    public Optional<LegajoTipo> buscarPorId(Integer id) {
        return repositorio.buscarPorId(id);
    }

    @Override
    public List<LegajoTipo> listar() {
        var idEstado = EstadoEnum.ELIMINADO.id();
        return repositorio.listarSinIdEstado(idEstado);
    }

    @Override
    public List<LegajoTipo> listarVigentes() {
        var idEstado = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstado(idEstado);
    }
}