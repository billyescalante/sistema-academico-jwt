package com.infinityjack.academico.service;

import com.infinityjack.academico.dto.UsuarioResponse;
import com.infinityjack.academico.entity.Rol;
import com.infinityjack.academico.entity.Usuario;
import com.infinityjack.academico.repository.MatriculaRepository;
import com.infinityjack.academico.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final ArchivoService archivoService;
    private final MatriculaRepository matriculaRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, ArchivoService archivoService, MatriculaRepository matriculaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.archivoService = archivoService;
        this.matriculaRepository = matriculaRepository;
    }

    public List<UsuarioResponse> listar() {
        return usuarioRepository.findAll().stream().map(UsuarioResponse::new).toList();
    }

    public List<UsuarioResponse> listarPorRol(String rol) {
        return usuarioRepository.findByRol(Rol.valueOf(rol)).stream().map(UsuarioResponse::new).toList();
    }

    public Usuario obtenerPorUsername(String username) {
        return usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    public UsuarioResponse crear(String nombre, String username, String password, String rol, String direccion, String telefono, MultipartFile foto) throws Exception {
        if (usuarioRepository.existsByUsername(username)) {
            throw new RuntimeException("El usuario ya existe");
        }

        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setUsername(username);
        usuario.setPassword(passwordEncoder.encode(password));
        usuario.setRol(Rol.valueOf(rol));
        usuario.setDireccion(direccion);
        usuario.setTelefono(telefono);
        archivoService.guardarFoto(usuario, foto);

        return new UsuarioResponse(usuarioRepository.save(usuario));
    }

    public UsuarioResponse editar(Long id, String nombre, String username, String password, String rol, String direccion, String telefono, MultipartFile foto) throws Exception {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setNombre(nombre);
        usuario.setUsername(username);
        usuario.setRol(Rol.valueOf(rol));
        usuario.setDireccion(direccion);
        usuario.setTelefono(telefono);

        if (password != null && !password.isBlank()) {
            usuario.setPassword(passwordEncoder.encode(password));
        }

        if (foto != null && !foto.isEmpty()) {
            archivoService.eliminarFoto(usuario);
            archivoService.guardarFoto(usuario, foto);
        }

        return new UsuarioResponse(usuarioRepository.save(usuario));
    }

    public UsuarioResponse editarPerfil(String username, String nombre, String direccion, String telefono, MultipartFile foto) throws Exception {
        Usuario usuario = obtenerPorUsername(username);
        usuario.setNombre(nombre);
        usuario.setDireccion(direccion);
        usuario.setTelefono(telefono);

        if (foto != null && !foto.isEmpty()) {
            archivoService.eliminarFoto(usuario);
            archivoService.guardarFoto(usuario, foto);
        }

        return new UsuarioResponse(usuarioRepository.save(usuario));
    }

    @Transactional
    public void eliminar(Long id) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        matriculaRepository.deleteByAlumno(usuario);
        archivoService.eliminarFoto(usuario);
        usuarioRepository.delete(usuario);
    }
}
