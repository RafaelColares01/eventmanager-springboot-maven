package com.rafael.EventManager.repository;

import com.rafael.EventManager.entity.Evento;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class EventoRepository {

    private List<Evento> listaDeEventos = new ArrayList<>();

    public Evento save(Evento evento) {
        listaDeEventos.add(evento);
        return evento;
    }

    public  List<Evento> findAll() {
        return listaDeEventos;
    }

    public Optional<Evento> findById(Long id) {
        return listaDeEventos.stream()
                .filter(evento -> evento.getId().equals(id))
                .findFirst();
    }
}
