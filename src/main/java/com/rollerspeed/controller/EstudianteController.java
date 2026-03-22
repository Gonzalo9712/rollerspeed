package com.rollerspeed.controller;

import com.rollerspeed.model.Estudiante;
import com.rollerspeed.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class EstudianteController {

    @Autowired
    private EstudianteRepository estudianteRepository;

    // 📋 LISTAR
    @GetMapping("/estudiantes")
    public String listar(Model model, @ModelAttribute("success") String success, @ModelAttribute("error") String error) {
        model.addAttribute("estudiantes", estudianteRepository.findAll());
        // Pasa los mensajes al template
        model.addAttribute("success", success);
        model.addAttribute("error", error);
        return "estudiantes/listar";
    }

    // 🆕 FORMULARIO
    @GetMapping("/estudiantes/nuevo")
    public String mostrarFormulario(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        return "estudiantes/form";
    }

    // 💾 GUARDAR
    @PostMapping("/estudiantes")
    public String guardar(@ModelAttribute Estudiante estudiante, RedirectAttributes redirectAttributes) {
        estudianteRepository.save(estudiante);
        redirectAttributes.addFlashAttribute("success", "Estudiante guardado correctamente");
        return "redirect:/estudiantes";
    }

    // ✏️ EDITAR
    @GetMapping("/estudiantes/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Estudiante estudiante = estudianteRepository.findById(id).orElse(null);
        model.addAttribute("estudiante", estudiante);
        return "estudiantes/form";
    }

    // 🗑 ELIMINAR con manejo de errores de FK
    @GetMapping("/estudiantes/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            estudianteRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("success", "Estudiante eliminado correctamente");
        } catch (DataIntegrityViolationException ex) {
            redirectAttributes.addFlashAttribute("error",
                "No se puede eliminar este estudiante porque tiene clases asociadas. " +
                "Primero elimine o reasigne sus clases.");
        }
        return "redirect:/estudiantes";
    }
}