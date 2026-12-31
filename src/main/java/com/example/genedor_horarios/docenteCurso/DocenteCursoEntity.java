package com.example.genedor_horarios.docenteCurso;

import com.example.genedor_horarios.curso.CursoEntity;
import com.example.genedor_horarios.docente.DocenteEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity(name = "DOCENTE_CURSO")
public class DocenteCursoEntity {
    @ManyToOne
    @JoinColumn(name = "curso_id")
    private CursoEntity curso;

    @ManyToOne
    @JoinColumn(name = "docente_id")
    private DocenteEntity docente;

    public DocenteCursoEntity() {}

    public DocenteCursoEntity (CursoEntity curso, DocenteEntity docente) {
        this.curso = curso;
        this.docente = docente;
    }

    public CursoEntity getCurso () {return  this.curso;}
    public void setCurso (CursoEntity curso) {this.curso = curso;}

    public DocenteEntity getDocente () {return this.docente;}
    public void setDocente (DocenteEntity docente) {this.docente = docente;}
}
