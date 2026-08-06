package com.labora.group.sigep.advanced.aplicacion.mapeo;

import org.mapstruct.BeanMapping;
import org.mapstruct.NullValueCheckStrategy;

public interface MapeoRqRsBase<Entidad, Rq, Rs> {
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Rs enDto(Entidad entidad);

    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Entidad enEntidad(Rq modelo);
}
