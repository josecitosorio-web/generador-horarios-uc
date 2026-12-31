package com.example.genedor_horarios.nrc;

import com.example.genedor_horarios.curso.Curso;

public class Nrc {
    
    private Long id;
    private String codigo;
    private String modalidad;
    private Boolean esPrincipal;

    public Nrc () {}

    public Nrc (String codigo, String modalidad, Boolean esPrincipal) {

        this.codigo = codigo;
        this.modalidad = modalidad;
        this.esPrincipal = esPrincipal;

    }

    public Long getId() {return this.id;}
    public void setId(Long id) { this.id = id;}

    public String getCodigo() {return this.codigo;}
    public void setCodigo(String codigo) { this.codigo = codigo;}

    public String getModalidad() {return this.modalidad;}
    public void setModalidad(String modalidad) { this.modalidad = modalidad;}

    public Boolean getEsPrincipal() {return this.esPrincipal;}
    public void setEsPrincipal(Boolean esPrincipal) { this.esPrincipal = esPrincipal;}

}
