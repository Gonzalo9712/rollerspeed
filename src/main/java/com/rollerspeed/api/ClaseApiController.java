package com.rollerspeed.api;

import com.rollerspeed.model.Clase;
import com.rollerspeed.service.ClaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clases")
public class ClaseApiController {

    @Autowired
    private ClaseService claseService;

    @GetMapping
    public List<Clase> listar() {
        return claseService.listar();
    }

    @GetMapping("/{id}")
    public Clase obtener(@PathVariable Long id) {
        return claseService.buscarPorId(id);
    }

    @PostMapping
    public Clase crear(@RequestBody Clase clase) {
        return claseService.guardar(clase);
    }

    @PutMapping("/{id}")
    public Clase actualizar(@PathVariable Long id, @RequestBody Clase clase) {
        clase.setId(id);
        return claseService.guardar(clase);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        claseService.eliminar(id);
    }

    @GetMapping("/estudiante/{id}")
    public List<Clase> porEstudiante(@PathVariable Long id) {
        return claseService.horarioPorEstudiante(id);
    }

    @GetMapping("/instructor/{id}")
    public List<Clase> porInstructor(@PathVariable Long id) {
        return claseService.horarioPorInstructor(id);
    }
}