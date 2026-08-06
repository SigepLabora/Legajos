package com.labora.group.sigep.advanced.presentacion.vistas;

import com.labora.group.sigep.advanced.dominio.constantes.Constantes;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import com.labora.group.sigep.advanced.dominio.constantes.Html;
import com.labora.group.sigep.advanced.dominio.utilitarios.ObjectUtil;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping(value = Url.MENU_RUTA)
public class MenuControlador {
    @GetMapping
    public String menu(HttpSession session, Model model) {
        var usuario = ObjectUtil.obtenerUsuarioSesion(session);
        var bienvenida = String.format("¡Bienvenid@ %s!", usuario.getNombre());
        model.addAttribute(Constantes.MENSAJE, bienvenida);
        return Html.MENU;
    }
}