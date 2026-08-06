package com.labora.group.sigep.advanced.infraestructura.persistencia.jpa;

import com.labora.group.sigep.advanced.dominio.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepositorioJpa extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByNombre(String nombre);
}