package com.labora.group.sigep.advanced.presentacion.controlador;

import com.labora.group.sigep.advanced.dominio.constantes.Html;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Controlador {
    @GetMapping(Url.LEGAJO_ADMINISTRADOR)
    public String legajoAdministrador() {
        return Html.LEGAJO_ADMINISTRADOR;
    }

    @GetMapping(Url.LEGAJO_INTERFACES)
    public String legajoInterfaces() {
        return Html.LEGAJO_INTERFACES;
    }

    @GetMapping(Url.LEGAJO_CONFIGURACION)
    public String legajoConfiguracion() {
        return Html.LEGAJO_CONFIGURACION;
    }
}