package com.rollerspeed.controller;

import com.rollerspeed.model.Clase;
import com.rollerspeed.model.Estudiante;
import com.rollerspeed.model.Instructor;
import com.rollerspeed.repository.ClaseRepository;
import com.rollerspeed.repository.EstudianteRepository;
import com.rollerspeed.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clases")
public class ClaseController {

    @Autowired
    private ClaseRepository claseRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    // =========================
    // LISTAR CLASES
    // =========================
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clases", claseRepository.findAll());
        return "clases/listar";
    }

    // =========================
    // FORMULARIO NUEVA CLASE
    // =========================
    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("clase", new Clase());
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        model.addAttribute("instructores", instructorRepository.findAll());
        return "clases/form";
    }

    // =========================
    // GUARDAR / ACTUALIZAR CLASE
    // =========================
    @PostMapping
    public String guardar(@ModelAttribute Clase clase) {
        claseRepository.save(clase);
        return "redirect:/clases";
    }

    // =========================
    // EDITAR CLASE
    // =========================
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Clase clase = claseRepository.findById(id).orElse(null);
        model.addAttribute("clase", clase);
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        model.addAttribute("instructores", instructorRepository.findAll());
        return "clases/form";
    }

    // =========================
    // ELIMINAR CLASE
    // =========================
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        claseRepository.deleteById(id);
        return "redirect:/clases";
    }

    // =========================
    // HORARIOS POR ESTUDIANTE
    // =========================
    @GetMapping("/horario/estudiante/{id}")
    public String horarioEstudiante(@PathVariable Long id, Model model) {
        List<Clase> clases = claseRepository.findByEstudianteId(id);
        model.addAttribute("clases", clases);
        return "clases/horario";
    }

    // =========================
    // HORARIOS POR INSTRUCTOR
    // =========================
    @GetMapping("/horario/instructor/{id}")
    public String horarioInstructor(@PathVariable Long id, Model model) {
        List<Clase> clases = claseRepository.findByInstructorId(id);
        model.addAttribute("clases", clases);
        return "clases/horario";
    }
}