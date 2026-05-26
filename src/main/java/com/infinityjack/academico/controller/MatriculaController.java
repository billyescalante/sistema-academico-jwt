package com.infinityjack.academico.controller;

import com.infinityjack.academico.dto.MatriculaResponse;
import com.infinityjack.academico.service.MatriculaService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin("*")
public class MatriculaController {
    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<MatriculaResponse> listar() {
        return matriculaService.listar();
    }

    @GetMapping("/alumno")
    @PreAuthorize("hasRole('ALUMNO')")
    public List<MatriculaResponse> porAlumno(Principal principal) {
        return matriculaService.porAlumno(principal.getName());
    }

    @GetMapping("/profesor")
    @PreAuthorize("hasRole('PROFESOR')")
    public List<MatriculaResponse> porProfesor(Principal principal) {
        return matriculaService.porProfesor(principal.getName());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MatriculaResponse> crear(@RequestParam Long alumnoId,
                                                   @RequestParam Long cursoId) {
        return ResponseEntity.ok(matriculaService.crear(alumnoId, cursoId));
    }

    @PutMapping("/{id}/notas")
    @PreAuthorize("hasRole('PROFESOR') or hasRole('ADMIN')")
    public ResponseEntity<MatriculaResponse> actualizarNotas(@PathVariable Long id,
                                                             @RequestParam Double nota1,
                                                             @RequestParam Double nota2,
                                                             @RequestParam Double nota3) {
        return ResponseEntity.ok(matriculaService.actualizarNotas(id, nota1, nota2, nota3));
    }

    @PutMapping("/{id}/asistencia")
    @PreAuthorize("hasRole('PROFESOR') or hasRole('ADMIN')")
    public ResponseEntity<MatriculaResponse> actualizarAsistencia(@PathVariable Long id,
                                                                  @RequestParam Integer asistencias,
                                                                  @RequestParam Integer faltas) {
        return ResponseEntity.ok(matriculaService.actualizarAsistencia(id, asistencias, faltas));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        matriculaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
