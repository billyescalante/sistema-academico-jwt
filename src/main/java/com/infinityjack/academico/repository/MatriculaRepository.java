package com.infinityjack.academico.repository;

import com.infinityjack.academico.entity.Curso;
import com.infinityjack.academico.entity.Matricula;
import com.infinityjack.academico.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findByAlumno(Usuario alumno);
    List<Matricula> findByCurso(Curso curso);
    List<Matricula> findByCursoProfesor(Usuario profesor);
    void deleteByAlumno(Usuario alumno);
    void deleteByCurso(Curso curso);
}
