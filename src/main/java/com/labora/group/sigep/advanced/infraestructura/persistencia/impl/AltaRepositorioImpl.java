package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.aplicacion.dto.legajo.administrador.LegajoAdminRqDto;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.modelo.Alta;
import com.labora.group.sigep.advanced.dominio.repositorio.AltaRepositorio;
import com.labora.group.sigep.advanced.dominio.utilitarios.IntUtil;
import com.labora.group.sigep.advanced.dominio.utilitarios.StringUtil;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.AltaRepositorioJpa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class AltaRepositorioImpl implements AltaRepositorio {
    private final AltaRepositorioJpa jpa;
    private final EntityManager entityManager;

    @Override
    public Integer contarAdministrador(LegajoAdminRqDto rq) {
        var respuesta = getConsultaAdministrador(Operacion.CONTADOR, rq);
        var contador = (Long) respuesta.getSingleResult();
        return contador.intValue();
    }

    @Override
    public List<Alta> listarAdministrador(LegajoAdminRqDto rq) {
        return getConsultaAdministrador(Operacion.LISTA, rq)
                    .getResultList();
    }

    @Override
    public List<Alta> listarPorIdEmpleadoOrdenadoMasRecientes(
            Integer idEmpleado) {
        return jpa.findByIdEmpleadoOrderLatest(idEmpleado);
    }

    @Override
    public List<Alta> listarContratosNoMigrados() {
        return jpa.findByContratoNotMigrado();
    }

    @Override
    public List<Alta> listarBajasNoMigradas() {
        return jpa.findByBajaNotMigrada();
    }

    @Override
    @Transactional
    public boolean contratoMigradoPorId(Integer id) {
        var bd = jpa.findById(id);
        if(bd.isEmpty())
            return false;
        bd.get().setMigrado(true);
        return true;
    }

    @Override
    @Transactional
    public boolean bajaMigradaPorId(Integer id) {
        var bd = jpa.findById(id);
        if(bd.isEmpty())
            return false;
        bd.get().setMigradoBaja(true);
        return true;
    }

    enum Operacion {
        CONTADOR, LISTA;
    }

    private Query getConsultaAdministrador(Operacion operacion,
                                           LegajoAdminRqDto rq) {
        var entidad = Optional.ofNullable(rq);
        var periodo = entidad.filter(LegajoAdminRqDto::isFiltradoPorPeriodo);
        var hayDatosPersonales = entidad.map(LegajoAdminRqDto::getDatosPersonales)
                .filter(StringUtil::tieneDatosTrim)
                .isPresent();
        var hayFiltroDesde = periodo.map(LegajoAdminRqDto::getDesde)
                .isPresent();
        var hayFiltroHasta = periodo.map(LegajoAdminRqDto::getHasta)
                .isPresent();
        var hayFiltroTipoSede = entidad.map(LegajoAdminRqDto::getIdTipoSede)
                .filter(IntUtil::esMayorACero)
                .isPresent();
        var hayFiltroDependencia = entidad.map(LegajoAdminRqDto::getIdDependencia).
                filter(IntUtil::esMayorACero)
                .isPresent();
        var hayFiltroRegimen = entidad.map(LegajoAdminRqDto::getIdRegimenLaboral)
                .filter(IntUtil::esMayorACero)
                .isPresent();
        var hayFiltroCondicion = entidad.map(LegajoAdminRqDto::getIdCondicionLaboral)
                .filter(IntUtil::esMayorACero)
                .isPresent();
        var hayFiltroEstadoEmpleado = entidad.map(LegajoAdminRqDto::getIdEstadoEmpleado)
                .filter(IntUtil::esMayorACero)
                .isPresent();

        var jpql = new StringBuilder();
        if(operacion == Operacion.LISTA)
            jpql.append(" SELECT a");
        else
            jpql.append(" SELECT COUNT(a)");

        jpql.append(" FROM Alta a");
        jpql.append(" JOIN FETCH a.empleado e");
        jpql.append(" JOIN FETCH a.cargo c");
        jpql.append(" JOIN FETCH a.dependencia d");
        jpql.append(" JOIN FETCH a.sede s");
        jpql.append(" JOIN FETCH s.tipoSede ts");
        jpql.append(" JOIN FETCH a.regimenLaboral rl");
        jpql.append(" JOIN FETCH a.condicionLaboral cl");
        jpql.append(" JOIN FETCH a.tipoIngreso ti");
        jpql.append(" WHERE a.estado.id IN (:estados)");

        if(hayDatosPersonales) {
            jpql.append(" AND (");
            jpql.append("  CONCAT(e.apellidoPaterno, ' ', e.apellidoMaterno, ' ', e.nombre) LIKE :nombres");
            jpql.append("  OR e.numeroIdentidad LIKE :numeroIdentidad");
            jpql.append(")");
        }
        if(hayFiltroDesde)
            jpql.append(" AND a.fechaIngreso >= :desde");
        if(hayFiltroHasta)
            jpql.append(" AND a.fechaIngreso <= :hasta");
        if(hayFiltroTipoSede)
            jpql.append(" AND a.sede.tipoSede.id = :tipoSede");
        if(hayFiltroDependencia)
            jpql.append(" AND a.dependencia.id = :dependencia");
        if(hayFiltroRegimen)
            jpql.append(" AND a.regimenLaboral.id = :regimen");
        if(hayFiltroCondicion)
            jpql.append(" AND a.condicionLaboral.id = :condicion");

        String sentencia = jpql.toString();
        if(operacion == Operacion.LISTA)
            sentencia += " ORDER BY CONCAT(e.apellidoPaterno, ' ', e.apellidoMaterno, ' ', e.nombre) ASC";
        else
            sentencia = sentencia.replace(" FETCH", "");

        Query query = entityManager.createQuery(sentencia);
        List<Integer> estados;
        if(hayFiltroEstadoEmpleado)
            estados = List.of(rq.getIdEstadoEmpleado());
        else
            estados = List.of(
                    EstadoEnum.VIGENTE.id(),
                    EstadoEnum.NO_VIGENTE.id());

        query.setParameter("estados", estados);

        if(hayDatosPersonales) {
            query.setParameter("nombres", "%" + rq.getDatosPersonales() + "%");
            query.setParameter("numeroIdentidad", rq.getDatosPersonales() + "%");
        }
        if(hayFiltroDesde)
            query.setParameter("desde", rq.getDesde());
        if(hayFiltroHasta)
            query.setParameter("hasta", rq.getHasta());
        if(hayFiltroTipoSede)
            query.setParameter("tipoSede", rq.getIdTipoSede());
        if(hayFiltroDependencia)
            query.setParameter("dependencia", rq.getIdDependencia());
        if(hayFiltroRegimen)
            query.setParameter("regimen", rq.getIdRegimenLaboral());
        if(hayFiltroCondicion)
            query.setParameter("condicion", rq.getIdCondicionLaboral());


        if(operacion == Operacion.LISTA && entidad.isPresent()) {
            query.setFirstResult(rq.getDesdePosicion());
            query.setMaxResults(rq.getCantidadRegistros());
        }

        return query;
    }
}
