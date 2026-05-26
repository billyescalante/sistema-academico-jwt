package com.infinityjack.academico.repository;

import com.infinityjack.academico.entity.Curso;
import com.infinityjack.academico.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByProfesor(Usuario profesor);
}
