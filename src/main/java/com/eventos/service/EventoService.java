package com.eventos.service;

import com.eventos.entities.evento;
import com.eventos.repositories.tareaRepositories;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventoService {
    private final tareaRepositories repo;

    public EventoService(tareaRepositories repo) {
        this.repo = repo;
    }

    public evento registrarEvento(evento e) {
        return repo.guardarEvento(e);
    }

    public List<evento> listarEventos() {
        return repo.listarEventos();
    }
}
