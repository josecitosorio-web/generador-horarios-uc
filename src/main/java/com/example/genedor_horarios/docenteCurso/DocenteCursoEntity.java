package com.example.genedor_horarios.docenteCurso;

import com.example.genedor_horarios.curso.Curso;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity(name = "DOCENTE_CURSO")
public class DocenteCursoEntity {
    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;

    @ManyToOne
    @JoinColumn(name = "docente_id")
    private Docente docente;

    public DocenteCursoEntity() {}
}
