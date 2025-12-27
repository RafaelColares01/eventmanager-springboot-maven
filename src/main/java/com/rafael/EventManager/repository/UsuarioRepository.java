package com.rafael.EventManager.repository;

import com.rafael.EventManager.entity.Usuario;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class UsuarioRepository {

    private List<Usuario> listaDeUsuarios = new ArrayList<>();

    public Usuario save(Usuario usuario) {
        listaDeUsuarios.add(usuario);
        return usuario;
    }

    public List<Usuario> findAll() {
        return listaDeUsuarios;
    }

    public Optional<Usuario> findByCpf(String cpf) {
        return listaDeUsuarios.stream()
                .filter(usuario -> usuario.getCpf().equals(cpf))
                .findFirst();
    }

}
