package com.eventos.service;

import com.eventos.entities.evento;
import com.eventos.entities.estudiante;
import com.eventos.repositories.tareaRepositories;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class estudianteService {
    private final tareaRepositories repo;

    public estudianteService(tareaRepositories repo) {
        this.repo = repo;
    }

    public estudiante registrarEstudiante(estudiante s) {
        return repo.guardarEstudiante(s);
    }

    public List<estudiante> listarEstudiantes() {
        return repo.listarEstudiantes();
    }

    public String inscribirEstudiante(Long idEstudiante, Long idEvento) {
        Optional<estudiante> estudiante = repo.buscarEstudiante(idEstudiante);
        Optional<evento> evento = repo.buscarEvento(idEvento);

        if (estudiante.isPresent() && evento.isPresent()) {
            estudiante.get().agregarEvento(evento.get());
            return "Inscripción realizada correctamente";
        }
        return "Error: estudiante o evento no encontrado";
    }

    public List<evento> eventosDeEstudiante(Long idEstudiante) {
        return repo.buscarEstudiante(idEstudiante)
                   .map(estudiante::getEventos)
                   .orElse(List.of());
    }
}
