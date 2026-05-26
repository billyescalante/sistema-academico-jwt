package com.infinityjack.academico.config;

import com.infinityjack.academico.entity.Curso;
import com.infinityjack.academico.entity.Matricula;
import com.infinityjack.academico.entity.Rol;
import com.infinityjack.academico.entity.Usuario;
import com.infinityjack.academico.repository.CursoRepository;
import com.infinityjack.academico.repository.MatriculaRepository;
import com.infinityjack.academico.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(UsuarioRepository usuarioRepository, CursoRepository cursoRepository, MatriculaRepository matriculaRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            Usuario admin = crearUsuario(usuarioRepository, passwordEncoder, "Administrador", "admin", "ROLE_ADMIN", "Av. Principal 123", "999111222");
            Usuario profesor = crearUsuario(usuarioRepository, passwordEncoder, "Profesor Demo", "profesor", "ROLE_PROFESOR", "Av. Docente 456", "999333444");
            Usuario alumno = crearUsuario(usuarioRepository, passwordEncoder, "Alumno Demo", "alumno", "ROLE_ALUMNO", "Av. Estudiante 789", "999555666");

            if (cursoRepository.count() == 0) {
                Curso curso = new Curso();
                curso.setNombre("Desarrollo Web");
                curso.setDescripcion("Curso de programación web con backend y frontend");
                curso.setProfesor(profesor);
                cursoRepository.save(curso);

                Matricula matricula = new Matricula();
                matricula.setAlumno(alumno);
                matricula.setCurso(curso);
                matricula.setNota1(15.0);
                matricula.setNota2(16.0);
                matricula.setNota3(17.0);
                matricula.setPromedio(16.0);
                matricula.setAsistencias(8);
                matricula.setFaltas(2);
                matriculaRepository.save(matricula);
            }
        };
    }

    private Usuario crearUsuario(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, String nombre, String username, String rol, String direccion, String telefono) {
        return usuarioRepository.findByUsername(username).orElseGet(() -> {
            Usuario usuario = new Usuario();
            usuario.setNombre(nombre);
            usuario.setUsername(username);
            usuario.setPassword(passwordEncoder.encode("123456"));
            usuario.setRol(Rol.valueOf(rol));
            usuario.setDireccion(direccion);
            usuario.setTelefono(telefono);
            return usuarioRepository.save(usuario);
        });
    }
}
