package com.labora.group.sigep.advanced.aplicacion.casouso.autenticacion;

import com.labora.group.sigep.advanced.dominio.modelo.Usuario;

public interface UsuarioServicio {
    Usuario autenticar(String usuario, String clave);
}