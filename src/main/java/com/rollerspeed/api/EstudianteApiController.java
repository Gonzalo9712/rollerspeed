package com.rollerspeed.api;

import com.rollerspeed.model.Estudiante;
import com.rollerspeed.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estudiantes")
public class EstudianteApiController {

    @Autowired
    private EstudianteService estudianteService;

    // GET /api/estudiantes
    @GetMapping
    public List<Estudiante> listar() {
        return estudianteService.listar();
    }

    // GET /api/estudiantes/{id}
    @GetMapping("/{id}")
    public Estudiante obtener(@PathVariable Long id) {
        return estudianteService.buscarPorId(id);
    }

    // POST /api/estudiantes
    @PostMapping
    public Estudiante crear(@RequestBody Estudiante estudiante) {
        return estudianteService.guardar(estudiante);
    }

    // PUT /api/estudiantes/{id}
    @PutMapping("/{id}")
    public Estudiante actualizar(@PathVariable Long id, @RequestBody Estudiante estudiante) {
        estudiante.setId(id);
        return estudianteService.guardar(estudiante);
    }

    // DELETE /api/estudiantes/{id}
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        estudianteService.eliminar(id);
    }
}