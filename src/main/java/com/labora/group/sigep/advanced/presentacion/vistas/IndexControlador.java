package com.labora.group.sigep.advanced.presentacion.vistas;

import com.labora.group.sigep.advanced.aplicacion.casouso.autenticacion//
        .UsuarioServicio;
import com.labora.group.sigep.advanced.dominio.constantes.Constantes;
import com.labora.group.sigep.advanced.dominio.constantes.EstadoEnum;
import com.labora.group.sigep.advanced.dominio.constantes.Html;
import com.labora.group.sigep.advanced.dominio.constantes.Url;
import com.labora.group.sigep.advanced.dominio.modelo.Usuario;
import com.labora.group.sigep.advanced.dominio.utilitarios.StringUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;

import static com.labora.group.sigep.advanced.dominio.utilitarios.StringUtil//
        .quitarEspacios;

@Controller
public class IndexControlador {
    public static final String USUARIO_FORMULARIO = "usuario";
    public static final String CONTRASENA_FORMULARIO = "clave";
    public static final String USUARIO = "usuario";
    public static final String CONTRASENA = "contraseña";

    @Autowired
    private UsuarioServicio usuarioServicio;

    @GetMapping(value = {"/", Url.INDEX_RUTA, Url.AUTENTICAR})
    public String index(Model model) {
        model.addAttribute(USUARIO, null);
        model.addAttribute(CONTRASENA, null);
        return Html.INDEX;
    }

    @GetMapping(Url.EXPIRADO)
    public String expirado() {
        return Html.EXPIRADO;
    }

    @GetMapping(Url.DESAUTENTICAR)
    public String desautenticar(HttpSession sesion) {
        sesion.invalidate();
        return Html.INDEX;
    }

    @PostMapping(Url.AUTENTICAR)
    public String autenticar(@RequestParam Map<String, String> parametros,
                             Model model, HttpSession session) {
        var errores = new ArrayList<String>();
        final var nombre = quitarEspacios(parametros.get(USUARIO_FORMULARIO));
        final var contrasena = parametros.get(CONTRASENA_FORMULARIO);

        if(StringUtil.noTieneDatos(nombre))
            errores.add(USUARIO);

        if(StringUtil.noTieneDatos(contrasena))
            errores.add(CONTRASENA);
        else if(contrasena.length() < 4)
            errores.add(CONTRASENA + " de 4 caracteres o más");

        model.addAttribute(USUARIO_FORMULARIO, nombre);
        model.addAttribute(CONTRASENA_FORMULARIO, contrasena);

        if(errores.isEmpty()) {
            Usuario usuario = usuarioServicio.autenticar(nombre, contrasena);
            if(usuario == null)
                model.addAttribute(Constantes.MENSAJE, "¡Datos incorrectos!");
            else if(usuario.getEstado().getId() != EstadoEnum.VIGENTE.id())
                model.addAttribute(Constantes.MENSAJE, "¡Usuario inactivo!");
            else {
                model.addAttribute(Constantes.MENSAJE, null);
                session.setAttribute(Constantes.USUARIO_SESION, usuario);
                return Url.redirigir(Html.MENU);
            }
        } else {
            var mensajeError = errores.stream()
                    .collect(Collectors.joining(" y ", "¡Ingrese ", "!"));
            model.addAttribute(Constantes.MENSAJE, mensajeError);
        }

        return Html.INDEX;
    }
}