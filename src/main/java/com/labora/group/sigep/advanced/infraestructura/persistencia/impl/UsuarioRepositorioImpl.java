package com.labora.group.sigep.advanced.infraestructura.persistencia.impl;

import com.labora.group.sigep.advanced.dominio.modelo.Usuario;
import com.labora.group.sigep.advanced.dominio.repositorio.UsuarioRepositorio;
import com.labora.group.sigep.advanced.infraestructura.persistencia.jpa.UsuarioRepositorioJpa;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UsuarioRepositorioImpl implements UsuarioRepositorio {
    private final UsuarioRepositorioJpa jpa;

    @Override
    public Optional<Usuario> buscarPorNombre(String nombre) {
        return jpa.findByNombre(nombre);
    }
}