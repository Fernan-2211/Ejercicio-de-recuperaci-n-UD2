package com.filmografia.model;

import java.time.LocalDateTime;

/**
 * Clase que representa a una Película en el modelo de datos.
 * 
 * @author Fernando Rodriguez Caro
 */
public class Pelicula {
    private int id;
    private String director;
    private String titulo;
    private LocalDateTime fecha;

    public Pelicula() {}

    public Pelicula(String director, String titulo, LocalDateTime fecha) {
        this.director = director;
        this.titulo = titulo;
        this.fecha = fecha;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
}
