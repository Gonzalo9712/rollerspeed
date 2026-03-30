package com.rollerspeed.service;

import com.rollerspeed.model.Estudiante;
import com.rollerspeed.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    // LISTAR TODOS
    public List<Estudiante> listar() {
        return estudianteRepository.findAll();
    }

    // GUARDAR (CREAR / ACTUALIZAR)
    public Estudiante guardar(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    // BUSCAR POR ID
    public Estudiante buscarPorId(Long id) {
        Optional<Estudiante> estudiante = estudianteRepository.findById(id);
        return estudiante.orElse(null);
    }

    // ELIMINAR
    public void eliminar(Long id) {
        estudianteRepository.deleteById(id);
    }
}