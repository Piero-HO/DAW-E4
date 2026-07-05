package com.helpdesk.msusuarios.service;

import com.helpdesk.msusuarios.entity.Usuario;
import com.helpdesk.msusuarios.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    // Listar todos
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    // Buscar por id
    public Optional<Usuario> buscarPorId(Long id) {
        return usuarioRepository.findById(id);
    }

    // Crear
    public Usuario crear(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // Actualizar
    public Usuario actualizar(Long id, Usuario datos) {
        return usuarioRepository.findById(id).map(usuario -> {
            usuario.setNombre(datos.getNombre());
            usuario.setEmail(datos.getEmail());
            usuario.setPassword(datos.getPassword());
            usuario.setRol(datos.getRol());
            return usuarioRepository.save(usuario);
        }).orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }

    // Eliminar
    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}