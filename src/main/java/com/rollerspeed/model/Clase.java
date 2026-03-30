package com.rollerspeed.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Clase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre; // Nombre de la clase

    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;

    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    @ManyToOne
    @JoinColumn(name = "estudiante_id")
    private Estudiante estudiante;

    // GETTERS Y SETTERS

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() { 
        return nombre; 
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }

    public LocalDate getFecha() { 
        return fecha; 
    }

    public void setFecha(LocalDate fecha) { 
        this.fecha = fecha; 
    }

    public LocalTime getHoraInicio() { 
        return horaInicio; 
    }

    public void setHoraInicio(LocalTime horaInicio) { 
        this.horaInicio = horaInicio; 
    }

    public LocalTime getHoraFin() { 
        return horaFin; 
    }

    public void setHoraFin(LocalTime horaFin) { 
        this.horaFin = horaFin; 
    }

    public Instructor getInstructor() { 
        return instructor; 
    }

    public void setInstructor(Instructor instructor) { 
        this.instructor = instructor; 
    }

    public Estudiante getEstudiante() { 
        return estudiante; 
    }

    public void setEstudiante(Estudiante estudiante) { 
        this.estudiante = estudiante; 
    }

    // Método opcional para mostrar rango de hora en Thymeleaf
    @Transient
    public String getHora() {
        return horaInicio + " - " + horaFin;
    }
}