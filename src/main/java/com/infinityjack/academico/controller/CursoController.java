package com.infinityjack.academico.controller;

import com.infinityjack.academico.dto.CursoResponse;
import com.infinityjack.academico.service.CursoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@CrossOrigin("*")
public class CursoController {
    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public List<CursoResponse> listar() {
        return cursoService.listar();
    }

    @GetMapping("/mis-cursos")
    @PreAuthorize("hasRole('PROFESOR')")
    public List<CursoResponse> misCursos(Principal principal) {
        return cursoService.cursosProfesor(principal.getName());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CursoResponse> crear(@RequestParam String nombre,
                                               @RequestParam String descripcion,
                                               @RequestParam Long profesorId) {
        return ResponseEntity.ok(cursoService.crear(nombre, descripcion, profesorId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CursoResponse> editar(@PathVariable Long id,
                                                @RequestParam String nombre,
                                                @RequestParam String descripcion,
                                                @RequestParam Long profesorId) {
        return ResponseEntity.ok(cursoService.editar(id, nombre, descripcion, profesorId));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cursoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
