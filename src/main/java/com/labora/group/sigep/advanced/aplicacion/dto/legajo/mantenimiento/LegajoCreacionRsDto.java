package com.labora.group.sigep.advanced.aplicacion.dto.legajo.mantenimiento;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
public class LegajoCreacionRsDto extends LegajoCreacionRqDto implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;
}