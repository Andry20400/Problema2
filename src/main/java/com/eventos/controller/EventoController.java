package com.eventos.controller;

import com.eventos.entities.evento;
import com.eventos.entities.estudiante;
import com.eventos.service.EventoService;
import com.eventos.service.estudianteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api")
public class EventoController {

    private final EventoService eventService;
    private final estudianteService studentService;

    public EventoController(EventoService eventService, estudianteService studentService) {
        this.eventService = eventService;
        this.studentService = studentService;
    }

    @PostMapping("eventos")
    public ResponseEntity<evento> registrarEvento(@RequestBody evento e) {return ResponseEntity.ok(eventService.registrarEvento(e));}

    @PostMapping("estudiantes")
    public ResponseEntity<estudiante> registrarEstudiante(@RequestBody estudiante s) {return ResponseEntity.ok(studentService.registrarEstudiante(s));}

    @PostMapping("inscribir{idEstudiante}{idEvento}")
    public ResponseEntity<String> inscribir(@PathVariable Long idEstudiante, @PathVariable Long idEvento) {return ResponseEntity.ok(studentService.inscribirEstudiante(idEstudiante, idEvento));}

    @GetMapping("estudiantes{id}/eventos")
    public ResponseEntity<List<evento>> eventosDeEstudiante(@PathVariable Long id) {return ResponseEntity.ok(studentService.eventosDeEstudiante(id));}

    @GetMapping("eventos")
    public ResponseEntity<List<evento>> listarEventos() {
        return ResponseEntity.ok(eventService.listarEventos());
    }
}
