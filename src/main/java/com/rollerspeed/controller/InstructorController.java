package com.rollerspeed.controller;

import com.rollerspeed.model.Instructor;
import com.rollerspeed.repository.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class InstructorController {

    @Autowired
    private InstructorRepository instructorRepository;

    @GetMapping("/instructores")
    public String listar(Model model) {
        model.addAttribute("instructores", instructorRepository.findAll());
        return "instructores/listar";
    }

    @GetMapping("/instructores/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("instructor", new Instructor());
        return "instructores/form";
    }

    @PostMapping("/instructores")
    public String guardar(@ModelAttribute Instructor instructor) {
        instructorRepository.save(instructor);
        return "redirect:/instructores";
    }

    @GetMapping("/instructores/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Instructor instructor = instructorRepository.findById(id).orElse(null);
        model.addAttribute("instructor", instructor);
        return "instructores/form";
    }

    @GetMapping("/instructores/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        instructorRepository.deleteById(id);
        return "redirect:/instructores";
    }
}