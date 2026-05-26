package com.infinityjack.academico.dto;

public class AuthResponse {
    private String token;
    private Long id;
    private String nombre;
    private String username;
    private String rol;
    private String direccion;
    private String telefono;
    private String fotoUrl;

    public AuthResponse(String token, Long id, String nombre, String username, String rol, String direccion, String telefono, String fotoUrl) {
        this.token = token;
        this.id = id;
        this.nombre = nombre;
        this.username = username;
        this.rol = rol;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fotoUrl = fotoUrl;
    }

    public String getToken() { return token; }
    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getUsername() { return username; }
    public String getRol() { return rol; }
    public String getDireccion() { return direccion; }
    public String getTelefono() { return telefono; }
    public String getFotoUrl() { return fotoUrl; }
}
