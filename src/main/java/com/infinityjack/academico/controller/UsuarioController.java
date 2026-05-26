package com.infinityjack.academico.controller;

import com.infinityjack.academico.dto.UsuarioResponse;
import com.infinityjack.academico.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin("*")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UsuarioResponse> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/rol/{rol}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('PROFESOR')")
    public List<UsuarioResponse> listarPorRol(@PathVariable String rol) {
        return usuarioService.listarPorRol(rol);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> crear(@RequestParam String nombre,
                                                 @RequestParam String username,
                                                 @RequestParam String password,
                                                 @RequestParam String rol,
                                                 @RequestParam(required = false) String direccion,
                                                 @RequestParam(required = false) String telefono,
                                                 @RequestParam(required = false) MultipartFile foto) throws Exception {
        return ResponseEntity.ok(usuarioService.crear(nombre, username, password, rol, direccion, telefono, foto));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UsuarioResponse> editar(@PathVariable Long id,
                                                  @RequestParam String nombre,
                                                  @RequestParam String username,
                                                  @RequestParam(required = false) String password,
                                                  @RequestParam String rol,
                                                  @RequestParam(required = false) String direccion,
                                                  @RequestParam(required = false) String telefono,
                                                  @RequestParam(required = false) MultipartFile foto) throws Exception {
        return ResponseEntity.ok(usuarioService.editar(id, nombre, username, password, rol, direccion, telefono, foto));
    }

    @PutMapping("/perfil")
    public ResponseEntity<UsuarioResponse> editarPerfil(Principal principal,
                                                        @RequestParam String nombre,
                                                        @RequestParam(required = false) String direccion,
                                                        @RequestParam(required = false) String telefono,
                                                        @RequestParam(required = false) MultipartFile foto) throws Exception {
        return ResponseEntity.ok(usuarioService.editarPerfil(principal.getName(), nombre, direccion, telefono, foto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
