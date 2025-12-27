package com.rafael.EventManager.service;

import com.rafael.EventManager.entity.Usuario;
import com.rafael.EventManager.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrarUsuario(Usuario usuario) {

        Optional<Usuario> existente = usuarioRepository.findByCpf(usuario.getCpf());
        if (existente.isPresent()) {
            throw new IllegalArgumentException("Erro: Já existe um usuário com este CPF!");
        }

        return usuarioRepository.save(usuario);
    }


}
