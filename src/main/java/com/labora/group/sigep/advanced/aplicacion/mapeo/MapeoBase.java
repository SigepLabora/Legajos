package com.labora.group.sigep.advanced.aplicacion.mapeo;

import org.mapstruct.BeanMapping;
import org.mapstruct.NullValueCheckStrategy;

public interface MapeoBase<Entidad, Dto> {
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Dto enDto(Entidad entidad);

    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Entidad enEntidad(Dto modelo);
}
