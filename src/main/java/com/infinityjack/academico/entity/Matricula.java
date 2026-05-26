package com.infinityjack.academico.entity;

import jakarta.persistence.*;

@Entity
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Usuario alumno;

    @ManyToOne
    private Curso curso;

    private Double nota1;
    private Double nota2;
    private Double nota3;
    private Double promedio;
    private Integer asistencias;
    private Integer faltas;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Usuario getAlumno() { return alumno; }
    public void setAlumno(Usuario alumno) { this.alumno = alumno; }
    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }
    public Double getNota1() { return nota1; }
    public void setNota1(Double nota1) { this.nota1 = nota1; }
    public Double getNota2() { return nota2; }
    public void setNota2(Double nota2) { this.nota2 = nota2; }
    public Double getNota3() { return nota3; }
    public void setNota3(Double nota3) { this.nota3 = nota3; }
    public Double getPromedio() { return promedio; }
    public void setPromedio(Double promedio) { this.promedio = promedio; }
    public Integer getAsistencias() { return asistencias; }
    public void setAsistencias(Integer asistencias) { this.asistencias = asistencias; }
    public Integer getFaltas() { return faltas; }
    public void setFaltas(Integer faltas) { this.faltas = faltas; }
}
