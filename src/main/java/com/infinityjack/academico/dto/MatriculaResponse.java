package com.infinityjack.academico.dto;

import com.infinityjack.academico.entity.Matricula;

public class MatriculaResponse {
    private Long id;
    private Long alumnoId;
    private String alumnoNombre;
    private String alumnoFoto;
    private Long cursoId;
    private String cursoNombre;
    private String profesorNombre;
    private Double nota1;
    private Double nota2;
    private Double nota3;
    private Double promedio;
    private Integer asistencias;
    private Integer faltas;

    public MatriculaResponse(Matricula matricula) {
        this.id = matricula.getId();
        this.alumnoId = matricula.getAlumno().getId();
        this.alumnoNombre = matricula.getAlumno().getNombre();
        this.alumnoFoto = matricula.getAlumno().getFotoUrl();
        this.cursoId = matricula.getCurso().getId();
        this.cursoNombre = matricula.getCurso().getNombre();
        this.profesorNombre = matricula.getCurso().getProfesor() != null ? matricula.getCurso().getProfesor().getNombre() : "";
        this.nota1 = matricula.getNota1();
        this.nota2 = matricula.getNota2();
        this.nota3 = matricula.getNota3();
        this.promedio = matricula.getPromedio();
        this.asistencias = matricula.getAsistencias();
        this.faltas = matricula.getFaltas();
    }

    public Long getId() { return id; }
    public Long getAlumnoId() { return alumnoId; }
    public String getAlumnoNombre() { return alumnoNombre; }
    public String getAlumnoFoto() { return alumnoFoto; }
    public Long getCursoId() { return cursoId; }
    public String getCursoNombre() { return cursoNombre; }
    public String getProfesorNombre() { return profesorNombre; }
    public Double getNota1() { return nota1; }
    public Double getNota2() { return nota2; }
    public Double getNota3() { return nota3; }
    public Double getPromedio() { return promedio; }
    public Integer getAsistencias() { return asistencias; }
    public Integer getFaltas() { return faltas; }
}
