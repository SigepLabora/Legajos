package com.labora.group.sigep.advanced.dominio.constantes;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class Url {
    public static final String API = "/api";
    public static final String BARRA = "/";
    public static final String CONTAR = "/contar";
    public static final String LISTAR = "/listar";
    public static final String ESTADOS_POR_EMPLEADO = "/estados/por-empleado";
    public static final String ESTADOS_POR_LEGAJO = "/estados/por-legajo";
    public static final String FOTO = "/foto";
    public static final String INDEX_RUTA = "/index";
    public static final String EXPIRADO = "/sesion_expirada";
    public static final String AUTENTICAR = "/autenticar";
    public static final String DESAUTENTICAR = "/desautenticar";
    public static final String COMBO = "/combo";
    public static final String MENU_RUTA = "/menu";
    public static final String LEGAJO_ADMINISTRADOR = "/administrador_legajo";
    public static final String LEGAJO_INTERFACES = "/interfaces_legajo";
    public static final String LEGAJO_CONFIGURACION = "/configuracion_legajo";
    public static final String LEGAJO = "/legajo";

    public static String redirigir(String url) {
        return "redirect:/" + url;
    }
}