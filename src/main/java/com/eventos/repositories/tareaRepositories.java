package com.eventos.repositories;

import com.eventos.entities.evento;
import com.eventos.entities.estudiante;
import java.util.*;

public class tareaRepositories {
    private final List<evento> eventos = new ArrayList<>();
    private final List<estudiante> estudiantes = new ArrayList<>();

    public evento guardarEvento(evento e) {
        eventos.add(e);
        return e;
    }

    public List<evento> listarEventos() {
        return eventos;
    }

    public estudiante guardarEstudiante(estudiante s) {
        estudiantes.add(s);
        return s;
    }
    public List<estudiante> listarEstudiantes() {
        return estudiantes;
    }

    public Optional<estudiante> buscarEstudiante(Long id) {
        return estudiantes.stream().filter(s -> s.getId().equals(id)).findFirst();
    }
    public Optional<evento> buscarEvento(Long id) {
        return eventos.stream().filter(e -> e.getId().equals(id)).findFirst();
    }
}
