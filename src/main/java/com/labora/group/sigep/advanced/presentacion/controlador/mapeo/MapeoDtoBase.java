package com.labora.group.sigep.advanced.presentacion.controlador.mapeo;

import org.mapstruct.BeanMapping;
import org.mapstruct.NullValueCheckStrategy;

public interface MapeoDtoBase<Modelo, Dto> {
    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Dto enDto(Modelo modelo);

    @BeanMapping(nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS)
    Modelo enEntidad(Dto modelo);
}