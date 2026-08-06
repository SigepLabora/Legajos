package com.labora.group.sigep.advanced.dominio.utilitarios;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static java.lang.Integer.parseInt;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class LocalDateUtil {
    private static final String EXPRESION_ANIO_MES_DIA = "\\d{4}.{1}\\d{1,2}.{1}\\d{1,2}.{1}";
    private static final String EXPRESION_DIA_MES_ANIO = "\\d{1,2}.{1}\\d{1,2}.{1}\\d{4}.{1}";
    private static final String BARRA = "/";
    private static final String GUION = "-";

    public static String enDMYSlash(LocalDate fecha) {
        if(fecha == null)
            return null;

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return fecha.format(dtf);
    }

    public static LocalDate desdeString(String fecha) {
        if(fecha == null)
            return null;

        boolean empiezaPorAnio = fecha.matches(EXPRESION_ANIO_MES_DIA);
        boolean empiezaPorDia = fecha.matches(EXPRESION_DIA_MES_ANIO);

        if(empiezaPorAnio || empiezaPorDia) {
            int indiceAnio = empiezaPorAnio ? 0 : 2;
            int indiceMes = 1;
            int indiceDia = empiezaPorDia ? 0 : 2;

            boolean hayBarra = fecha.indexOf(BARRA) > -1;
            boolean hayGuion = fecha.indexOf(GUION) > -1;
            if(hayBarra || hayGuion) {
                String separador = hayGuion ? GUION : BARRA;
                String[] partes = fecha.split(separador);

                int anio = parseInt(partes[indiceAnio]);
                int mes = parseInt(partes[indiceMes]);
                int dia = parseInt(partes[indiceDia]);

                return LocalDate.of(anio, mes, dia);
            }
        }

        return null;
    }
}