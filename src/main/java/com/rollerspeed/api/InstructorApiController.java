package com.rollerspeed.api;

import com.rollerspeed.model.Instructor;
import com.rollerspeed.service.InstructorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/instructores")
public class InstructorApiController {

    @Autowired
    private InstructorService instructorService;

    @GetMapping
    public List<Instructor> listar() {
        return instructorService.listar();
    }

    @GetMapping("/{id}")
    public Instructor obtener(@PathVariable Long id) {
        return instructorService.buscarPorId(id);
    }

    @PostMapping
    public Instructor crear(@RequestBody Instructor instructor) {
        return instructorService.guardar(instructor);
    }

    @PutMapping("/{id}")
    public Instructor actualizar(@PathVariable Long id, @RequestBody Instructor instructor) {
        instructor.setId(id);
        return instructorService.guardar(instructor);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        instructorService.eliminar(id);
    }
}