package com.labora.group.sigep.advanced.aplicacion.servicio.autenticacion;

import com.labora.group.sigep.advanced.aplicacion.casouso.autenticacion.UsuarioServicio;
import com.labora.group.sigep.advanced.dominio.modelo.Usuario;
import com.labora.group.sigep.advanced.dominio.repositorio.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioServicioImpl implements UsuarioServicio {
    private final UsuarioRepositorio repositorio;

    @Override
    public Usuario autenticar(String usuario, String clave) {
        return repositorio.buscarPorNombre(usuario)
                .filter(x -> x.getClave().equalsIgnoreCase(clave))
                .orElse(null);
    }
}