package com.example.genedor_horarios.docenteCurso;

import com.example.genedor_horarios.curso.Curso;
import com.example.genedor_horarios.docente.Docente;

public class DocenteCurso {
    
    private Curso curso;
    private Docente docente;

    public DocenteCurso () {}

    public DocenteCurso (Curso curso, Docente docente){
        this.curso = curso;
        this.docente = docente;
    }

    public Curso getCurso () {return this.curso;}
    public void setCurso (Curso curso) {this.curso = curso;}

    public Docente getDocente () {return  this.docente;}
    public void setDocente (Docente docente) {this.docente = docente;}

}
