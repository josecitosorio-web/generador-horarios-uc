package com.example.genedor_horarios.curso;

public class Curso {
    
    private Long id;
    private String codigo;
    private String nombre;
    private Integer horasTeoricas;
    private Integer horasPracticas;
    private Integer creditos;
    private TipoCurso tipoCurso;
    private Integer ciclo;

    public Curso () {}

    public Curso (String codigo, String nombre, Integer horasTeoricas, Integer horasPracticas, Integer creditos,
            TipoCurso tipoCurso, Integer ciclo) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.horasTeoricas = horasTeoricas;
        this.horasPracticas = horasPracticas;
        this.creditos = creditos;
        this.tipoCurso = tipoCurso;
        this.ciclo = ciclo;

    }

    public Long getId() { return this.id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() {return this.codigo;}
    public void setCodigo(String codigo) { this.codigo = codigo;}

    public String getNombre() {return this.nombre;}
    public void setNombre(String nombre) { this.nombre = nombre;}

    public Integer getHorasTeoricas() {return this.horasTeoricas;}
    public void setHorasTeoricas( Integer horasTeoricas){this.horasTeoricas = horasTeoricas;}

    public Integer getHorasPracticas() {return this.horasPracticas;}
    public void setHorasPracticas( Integer horasPracticas){this.horasPracticas = horasPracticas;}

    public Integer getCreditos() {return this.creditos;}
    public void setCreditos(Integer creditos) { this.creditos = creditos;}
    
    public TipoCurso getTipoCurso () { return  this.tipoCurso;}
    public void setTipoCurso ( TipoCurso tipoCurso) {this.tipoCurso = tipoCurso;}

    public Integer getCiclo () {return  this.ciclo;}
    public void setCiclo (Integer ciclo) {this.ciclo = ciclo;}

    

}
