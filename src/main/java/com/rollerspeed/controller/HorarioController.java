package com.rollerspeed.controller;

import com.rollerspeed.model.Clase;
import com.rollerspeed.repository.ClaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HorarioController {

    @Autowired
    private ClaseRepository claseRepository;

    // Mostrar horario completo
    @GetMapping("/horario")
    public String listarHorario(Model model) {
        model.addAttribute("clases", claseRepository.findAll());
        return "horario/listar";
    }

    // Mostrar horario filtrado por estudiantes
    @GetMapping("/horario/estudiantes")
    public String horarioEstudiantes(Model model) {
        model.addAttribute("clases", claseRepository.findAll()); // Aquí luego podrías filtrar por estudiante si quieres
        return "horario/listar_estudiantes";
    }

    // Mostrar horario filtrado por instructor
    @GetMapping("/horario/instructor")
    public String horarioInstructor(Model model) {
        model.addAttribute("clases", claseRepository.findAll()); // Aquí luego podrías filtrar por instructor
        return "horario/listar_instructor";
    }
}