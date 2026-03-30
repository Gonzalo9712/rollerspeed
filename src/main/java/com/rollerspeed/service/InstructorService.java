package com.rollerspeed.service;

import com.rollerspeed.model.Instructor;
import com.rollerspeed.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {

    @Autowired
    private InstructorRepository instructorRepository;

    // LISTAR TODOS
    public List<Instructor> listar() {
        return instructorRepository.findAll();
    }

    // GUARDAR (CREAR / ACTUALIZAR)
    public Instructor guardar(Instructor instructor) {
        return instructorRepository.save(instructor);
    }

    // BUSCAR POR ID
    public Instructor buscarPorId(Long id) {
        Optional<Instructor> instructor = instructorRepository.findById(id);
        return instructor.orElse(null);
    }

    // ELIMINAR
    public void eliminar(Long id) {
        instructorRepository.deleteById(id);
    }
}