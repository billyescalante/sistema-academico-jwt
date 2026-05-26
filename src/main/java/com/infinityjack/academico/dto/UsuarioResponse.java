package com.infinityjack.academico.dto;

import com.infinityjack.academico.entity.Usuario;

public class UsuarioResponse {
    private Long id;
    private String nombre;
    private String username;
    private String rol;
    private String direccion;
    private String telefono;
    private String fotoUrl;

    public UsuarioResponse(Usuario usuario) {
        this.id = usuario.getId();
        this.nombre = usuario.getNombre();
        this.username = usuario.getUsername();
        this.rol = usuario.getRol().name();
        this.direccion = usuario.getDireccion();
        this.telefono = usuario.getTelefono();
        this.fotoUrl = usuario.getFotoUrl();
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getUsername() { return username; }
    public String getRol() { return rol; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public String getFotoUrl() { return fotoUrl; }
}
