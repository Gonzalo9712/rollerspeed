package com.rollerspeed.controller;

import com.rollerspeed.model.Instructor;
import com.rollerspeed.model.Estudiante;
import com.rollerspeed.repository.InstructorRepository;
import com.rollerspeed.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inscripcion")
public class InscripcionController {

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    // ===========================
    // INSTRUCTORES
    // ===========================

    // Mostrar formulario nuevo instructor + lista
    @GetMapping("/instructor")
    public String mostrarFormularioInstructor(Model model) {
        model.addAttribute("instructor", new Instructor());
        model.addAttribute("instructores", instructorRepository.findAll());
        return "inscripcion/instructor";
    }

    // Guardar o actualizar instructor
    @PostMapping("/instructor")
    public String guardarInstructor(@ModelAttribute Instructor instructor) {
        instructorRepository.save(instructor);
        return "redirect:/inscripcion/instructor";
    }

    // Editar instructor
    @GetMapping("/instructor/editar/{id}")
    public String editarInstructor(@PathVariable Long id, Model model) {
        Instructor instructor = instructorRepository.findById(id).orElse(new Instructor());
        model.addAttribute("instructor", instructor);
        model.addAttribute("instructores", instructorRepository.findAll());
        return "inscripcion/instructor";
    }

    // Eliminar instructor
    @GetMapping("/instructor/eliminar/{id}")
    public String eliminarInstructor(@PathVariable Long id, Model model) {
        try {
            instructorRepository.deleteById(id);
        } catch (Exception e) {
            model.addAttribute("error", "No se puede eliminar este instructor porque está asociado a una clase.");
        }
        model.addAttribute("instructor", new Instructor());
        model.addAttribute("instructores", instructorRepository.findAll());
        return "inscripcion/instructor";
    }

    // ===========================
    // ESTUDIANTES
    // ===========================

    // Mostrar formulario nuevo estudiante + lista
    @GetMapping("/estudiantes")
    public String mostrarFormularioEstudiante(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        return "inscripcion/estudiantes";
    }

    // Guardar o actualizar estudiante
    @PostMapping("/estudiantes")
    public String guardarEstudiante(@ModelAttribute Estudiante estudiante) {
        estudianteRepository.save(estudiante);
        return "redirect:/inscripcion/estudiantes";
    }

    // Editar estudiante
    @GetMapping("/estudiantes/editar/{id}")
    public String editarEstudiante(@PathVariable Long id, Model model) {
        Estudiante estudiante = estudianteRepository.findById(id).orElse(new Estudiante());
        model.addAttribute("estudiante", estudiante);
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        return "inscripcion/estudiantes";
    }

    // Eliminar estudiante
    @GetMapping("/estudiantes/eliminar/{id}")
    public String eliminarEstudiante(@PathVariable Long id, Model model) {
        try {
            estudianteRepository.deleteById(id);
        } catch (Exception e) {
            model.addAttribute("error", "No se puede eliminar este estudiante porque está asociado a una clase.");
        }
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        return "inscripcion/estudiantes";
    }
}