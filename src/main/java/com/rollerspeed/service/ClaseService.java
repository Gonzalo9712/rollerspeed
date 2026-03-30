package com.rollerspeed.service;

import com.rollerspeed.model.Clase;
import com.rollerspeed.repository.ClaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClaseService {

    @Autowired
    private ClaseRepository claseRepository;

    // LISTAR TODAS LAS CLASES
    public List<Clase> listar() {
        return claseRepository.findAll();
    }

    // GUARDAR (CREAR / ACTUALIZAR)
    public Clase guardar(Clase clase) {
        return claseRepository.save(clase);
    }

    // BUSCAR POR ID
    public Clase buscarPorId(Long id) {
        Optional<Clase> clase = claseRepository.findById(id);
        return clase.orElse(null);
    }

    // ELIMINAR
    public void eliminar(Long id) {
        claseRepository.deleteById(id);
    }

    // HORARIO POR ESTUDIANTE
    public List<Clase> horarioPorEstudiante(Long estudianteId) {
        return claseRepository.findByEstudianteId(estudianteId);
    }

    // HORARIO POR INSTRUCTOR
    public List<Clase> horarioPorInstructor(Long instructorId) {
        return claseRepository.findByInstructorId(instructorId);
    }
}