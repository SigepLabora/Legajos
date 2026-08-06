package com.labora.group.sigep.advanced.aplicacion.servicio.legajo;

import com.labora.group.sigep.advanced.aplicacion.casouso.legajo.LegajoSeccionServicio;
import com.labora.group.sigep.advanced.dominio.constantes.Errores;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.LegajoSeccion;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoSeccionRepositorio;
import com.labora.group.sigep.advanced.dominio.repositorio.LegajoTipoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class LegajoSeccionServicioImpl implements LegajoSeccionServicio {
    private final LegajoSeccionRepositorio repositorio;
    private final LegajoTipoRepositorio legajoTipoRepositorio;

    @Override
    public Optional<LegajoSeccion> crear(LegajoSeccion entidad) {
        return repositorio.crear(entidad);
    }

    @Override
    public Optional<LegajoSeccion> editar(LegajoSeccion entidad) {
        return repositorio.editar(entidad);
    }

    @Override
    @Transactional
    public void eliminarPorId(Integer id) {
        var bd = repositorio.buscarPorId(id).orElseThrow();
        bd.setEstado(EstadoEnum.ELIMINADO.entidad());
    }

    @Override
    public Optional<LegajoSeccion> buscarPorId(Integer id) {
        return repositorio.buscarPorId(id);
    }

    @Override
    public List<LegajoSeccion> listarPorIdLegajoTipo(int idLegajoTipo) {
        var e = EstadoEnum.ELIMINADO.id();
        return repositorio.listarSinIdEstadoPorIdLegajoTipo(e, idLegajoTipo);
    }

    @Override
    public List<LegajoSeccion> listarVigentesPorIdLegajoTipo(int idLegajoTipo) {
        legajoTipoRepositorio.buscarPorId(idLegajoTipo)
                .orElseThrow(Errores.NO_EXISTE_LEGAJO_TIPO::generar);
        var e = EstadoEnum.VIGENTE.id();
        return repositorio.listarPorIdEstadoEIdLegajoTipo(e, idLegajoTipo);
    }
}