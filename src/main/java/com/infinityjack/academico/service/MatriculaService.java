package com.infinityjack.academico.service;

import com.infinityjack.academico.dto.MatriculaResponse;
import com.infinityjack.academico.entity.Curso;
import com.infinityjack.academico.entity.Matricula;
import com.infinityjack.academico.entity.Usuario;
import com.infinityjack.academico.repository.CursoRepository;
import com.infinityjack.academico.repository.MatriculaRepository;
import com.infinityjack.academico.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MatriculaService {
    private final MatriculaRepository matriculaRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;

    public MatriculaService(MatriculaRepository matriculaRepository, UsuarioRepository usuarioRepository, CursoRepository cursoRepository) {
        this.matriculaRepository = matriculaRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
    }

    public List<MatriculaResponse> listar() {
        return matriculaRepository.findAll().stream().map(MatriculaResponse::new).toList();
    }

    public List<MatriculaResponse> porAlumno(String username) {
        Usuario alumno = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        return matriculaRepository.findByAlumno(alumno).stream().map(MatriculaResponse::new).toList();
    }

    public List<MatriculaResponse> porProfesor(String username) {
        Usuario profesor = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Profesor no encontrado"));
        return matriculaRepository.findByCursoProfesor(profesor).stream().map(MatriculaResponse::new).toList();
    }

    public MatriculaResponse crear(Long alumnoId, Long cursoId) {
        Usuario alumno = usuarioRepository.findById(alumnoId).orElseThrow(() -> new RuntimeException("Alumno no encontrado"));
        Curso curso = cursoRepository.findById(cursoId).orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        Matricula matricula = new Matricula();
        matricula.setAlumno(alumno);
        matricula.setCurso(curso);
        matricula.setNota1(0.0);
        matricula.setNota2(0.0);
        matricula.setNota3(0.0);
        matricula.setPromedio(0.0);
        matricula.setAsistencias(0);
        matricula.setFaltas(0);

        return new MatriculaResponse(matriculaRepository.save(matricula));
    }

    public MatriculaResponse actualizarNotas(Long id, Double nota1, Double nota2, Double nota3) {
        Matricula matricula = matriculaRepository.findById(id).orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));
        matricula.setNota1(nota1);
        matricula.setNota2(nota2);
        matricula.setNota3(nota3);
        matricula.setPromedio((nota1 + nota2 + nota3) / 3);
        return new MatriculaResponse(matriculaRepository.save(matricula));
    }

    public MatriculaResponse actualizarAsistencia(Long id, Integer asistencias, Integer faltas) {
        Matricula matricula = matriculaRepository.findById(id).orElseThrow(() -> new RuntimeException("Matrícula no encontrada"));
        matricula.setAsistencias(asistencias);
        matricula.setFaltas(faltas);
        return new MatriculaResponse(matriculaRepository.save(matricula));
    }

    public void eliminar(Long id) {
        matriculaRepository.deleteById(id);
    }
}
