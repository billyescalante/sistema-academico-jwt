package com.infinityjack.academico.dto;

import com.infinityjack.academico.entity.Curso;

public class CursoResponse {
    private Long id;
    private String nombre;
    private String descripcion;
    private Long profesorId;
    private String profesorNombre;

    public CursoResponse(Curso curso) {
        this.id = curso.getId();
        this.nombre = curso.getNombre();
        this.descripcion = curso.getDescripcion();
        if (curso.getProfesor() != null) {
            this.profesorId = curso.getProfesor().getId();
            this.profesorNombre = curso.getProfesor().getNombre();
        }
    }

    public Long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public Long getProfesorId() { return profesorId; }
    public String getProfesorNombre() { return profesorNombre; }
}
