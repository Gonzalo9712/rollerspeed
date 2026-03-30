package com.rollerspeed.controller;

import com.rollerspeed.model.Clase;
import com.rollerspeed.service.ClaseService;
import com.rollerspeed.service.EstudianteService;
import com.rollerspeed.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/clases")
public class ClaseController {

    @Autowired
    private ClaseService claseService;

    @Autowired
    private EstudianteService estudianteService;

    @Autowired
    private InstructorService instructorService;

    // LISTAR CLASES
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clases", claseService.listar());
        return "clases/listar";
    }

    // FORMULARIO NUEVA CLASE
    @GetMapping("/nuevo")
    public String formulario(Model model) {
        model.addAttribute("clase", new Clase());
        model.addAttribute("estudiantes", estudianteService.listar());
        model.addAttribute("instructores", instructorService.listar());
        return "clases/form";
    }

    // GUARDAR / ACTUALIZAR
    @PostMapping
    public String guardar(@ModelAttribute Clase clase) {
        claseService.guardar(clase);
        return "redirect:/clases";
    }

    // EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Clase clase = claseService.buscarPorId(id);
        model.addAttribute("clase", clase);
        model.addAttribute("estudiantes", estudianteService.listar());
        model.addAttribute("instructores", instructorService.listar());
        return "clases/form";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        claseService.eliminar(id);
        return "redirect:/clases";
    }

    // HORARIOS POR ESTUDIANTE
    @GetMapping("/horario/estudiante/{id}")
    public String horarioEstudiante(@PathVariable Long id, Model model) {
        List<Clase> clases = claseService.horarioPorEstudiante(id);
        model.addAttribute("clases", clases);
        return "clases/horario";
    }

    // HORARIOS POR INSTRUCTOR
    @GetMapping("/horario/instructor/{id}")
    public String horarioInstructor(@PathVariable Long id, Model model) {
        List<Clase> clases = claseService.horarioPorInstructor(id);
        model.addAttribute("clases", clases);
        return "clases/horario";
    }
}