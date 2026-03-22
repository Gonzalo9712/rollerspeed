package com.rollerspeed.repository;

import com.rollerspeed.model.Clase;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClaseRepository extends JpaRepository<Clase, Long> {
    List<Clase> findByEstudianteId(Long estudianteId);
    List<Clase> findByInstructorId(Long instructorId);
}