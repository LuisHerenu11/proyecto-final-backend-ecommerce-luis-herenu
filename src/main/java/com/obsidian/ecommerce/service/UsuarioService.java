package com.obsidian.ecommerce.service;

import com.obsidian.ecommerce.exception.ResourceNotFoundException;
import com.obsidian.ecommerce.model.Usuario;
import com.obsidian.ecommerce.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario obtenerPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
    }

    public Usuario crear(Usuario usuario) {
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre del usuario es obligatorio");
        }
        if (usuario.getEmail() == null || usuario.getEmail().isBlank()) {
            throw new IllegalArgumentException("El email del usuario es obligatorio");
        }
        if (usuarioRepository.findByEmail(usuario.getEmail().trim()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un usuario registrado con ese email");
        }
        usuario.setNombre(usuario.getNombre().trim());
        usuario.setEmail(usuario.getEmail().trim());
        return usuarioRepository.save(usuario);
    }
}
