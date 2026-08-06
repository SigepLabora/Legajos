package com.labora.group.sigep.advanced.dominio.repositorio;

import com.labora.group.sigep.advanced.dominio.modelo.Usuario;

import java.util.Optional;

public interface UsuarioRepositorio {
    Optional<Usuario> buscarPorNombre(String nombre);
}