package com.rollerspeed.controller;

import com.rollerspeed.model.Instructor;
import com.rollerspeed.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    @GetMapping("/instructores")
    public String listar(Model model) {
        model.addAttribute("instructores", instructorService.listar());
        return "instructores/listar";
    }

    @GetMapping("/instructores/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("instructor", new Instructor());
        return "instructores/form";
    }

    @PostMapping("/instructores")
    public String guardar(@ModelAttribute Instructor instructor) {
        instructorService.guardar(instructor);
        return "redirect:/instructores";
    }

    @GetMapping("/instructores/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Instructor instructor = instructorService.buscarPorId(id);
        model.addAttribute("instructor", instructor);
        return "instructores/form";
    }

    @GetMapping("/instructores/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        instructorService.eliminar(id);
        return "redirect:/instructores";
    }
}