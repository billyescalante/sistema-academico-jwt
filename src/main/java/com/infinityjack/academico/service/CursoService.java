package com.infinityjack.academico.service;

import com.infinityjack.academico.dto.CursoResponse;
import com.infinityjack.academico.entity.Curso;
import com.infinityjack.academico.entity.Usuario;
import com.infinityjack.academico.repository.CursoRepository;
import com.infinityjack.academico.repository.MatriculaRepository;
import com.infinityjack.academico.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CursoService {
    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;
    private final MatriculaRepository matriculaRepository;

    public CursoService(CursoRepository cursoRepository, UsuarioRepository usuarioRepository, MatriculaRepository matriculaRepository) {
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
        this.matriculaRepository = matriculaRepository;
    }

    public List<CursoResponse> listar() {
        return cursoRepository.findAll().stream().map(CursoResponse::new).toList();
    }

    public List<CursoResponse> cursosProfesor(String username) {
        Usuario profesor = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        return cursoRepository.findByProfesor(profesor).stream().map(CursoResponse::new).toList();
    }

    public CursoResponse crear(String nombre, String descripcion, Long profesorId) {
        Usuario profesor = usuarioRepository.findById(profesorId).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        Curso curso = new Curso();
        curso.setNombre(nombre);
        curso.setDescripcion(descripcion);
        curso.setProfesor(profesor);
        return new CursoResponse(cursoRepository.save(curso));
    }

    public CursoResponse editar(Long id, String nombre, String descripcion, Long profesorId) {
        Curso curso = cursoRepository.findById(id).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        Usuario profesor = usuarioRepository.findById(profesorId).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        curso.setNombre(nombre);
        curso.setDescripcion(descripcion);
        curso.setProfesor(profesor);
        return new CursoResponse(cursoRepository.save(curso));
    }

    @Transactional
    public void eliminar(Long id) {
        Curso curso = cursoRepository.findById(id).orElseThrow(() -> new RuntimeException("Curso no encontrado"));
        matriculaRepository.deleteByCurso(curso);
        cursoRepository.delete(curso);
    }
}
