package com.labora.group.sigep.advanced.dominio.utilitarios;

import com.labora.group.sigep.advanced.dominio.constantes.Constantes;
import com.labora.group.sigep.advanced.dominio.modelo.Usuario;
import jakarta.servlet.http.HttpSession;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ObjectUtil {
    public static Usuario obtenerUsuarioSesion(HttpSession session) {
        return (Usuario) session.getAttribute(Constantes.USUARIO_SESION);
    }
}