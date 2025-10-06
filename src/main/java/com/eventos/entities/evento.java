package com.eventos.entities;

import java.time.LocalDate;

public class evento {
    private Long id;
    private String nombre;
    private LocalDate fecha;
    private int duracion;
    private String modalidad;

    public evento() {}

    public evento(Long id, String nombre, LocalDate fecha, int duracion, String modalidad) {
        this.id = id;
        this.nombre = nombre;
        this.fecha = fecha;
        this.duracion = duracion;
        this.modalidad = modalidad;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public int getDuracion() { return duracion; }
    public void setDuracion(int duracion) { this.duracion = duracion; }

    public String getModalidad() { return modalidad; }
    public void setModalidad(String modalidad) { this.modalidad = modalidad; }
}
