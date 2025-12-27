package com.rafael.EventManager.repository;

import com.rafael.EventManager.entity.Ingresso;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class IngressoRepository {

    private List<Ingresso> listaDeIngressos = new ArrayList<>();

    public Ingresso save(Ingresso ingresso) {
        listaDeIngressos.add(ingresso);
        return ingresso;
    }

    public List<Ingresso> findAll() {
        return listaDeIngressos;
    }
}

