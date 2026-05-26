package com.infinityjack.academico.service;

import com.infinityjack.academico.dto.MatriculaResponse;
import com.infinityjack.academico.entity.Rol;
import com.infinityjack.academico.repository.CursoRepository;
import com.infinityjack.academico.repository.MatriculaRepository;
import com.infinityjack.academico.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EstadisticaService {
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;

    public EstadisticaService(UsuarioRepository usuarioRepository, CursoRepository cursoRepository, MatriculaRepository matriculaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
    }

    public Map<String, Object> generales() {
        List<MatriculaResponse> matriculas = matriculaRepository.findAll().stream().map(MatriculaResponse::new).toList();

        long aprobados = matriculas.stream().filter(m -> m.getPromedio() != null && m.getPromedio() >= 11).count();
        long desaprobados = matriculas.size() - aprobados;

        List<String> alumnos = matriculas.stream().map(MatriculaResponse::getAlumnoNombre).toList();
        List<Double> promedios = matriculas.stream().map(m -> m.getPromedio() == null ? 0.0 : m.getPromedio()).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("totalAlumnos", usuarioRepository.countByRol(Rol.ROLE_ALUMNO));
        data.put("totalProfesores", usuarioRepository.countByRol(Rol.ROLE_PROFESOR));
        data.put("totalCursos", cursoRepository.count());
        data.put("totalMatriculas", matriculaRepository.count());
        data.put("aprobados", aprobados);
        data.put("desaprobados", desaprobados);
        data.put("alumnos", alumnos);
        data.put("promedios", promedios);
        return data;
    }
}
