package com.example.genedor_horarios.docente;


public class Docente {
    
    private Long id;
    private String nombreDocente;
    private Integer horasLectivas;
    private DisponibilidadDocente disponibilidad;

    public Docente () {}

    public Docente (String nombreDocente, Integer horasLectivas,  DisponibilidadDocente disponibilidad) {
        this.nombreDocente = nombreDocente;
        this.horasLectivas = horasLectivas;
        this.disponibilidad = disponibilidad;
    }

    public Long getId() {return  this.id;}
    public void setId(Long id) {this.id = id;}

    public String getNombreDocente () {return  this.nombreDocente;}
    public void setNombreDocente (String nombreDocente) {this.nombreDocente =nombreDocente; }

    public Integer getHorasLectivas () {return this.horasLectivas;}
    public void setHorasLectivas (Integer horasLectivas) {this.horasLectivas = horasLectivas;}

    public DisponibilidadDocente getDisponibilidad () {return this.disponibilidad;}
    public void setDisponibilidad (DisponibilidadDocente disponibilidad) {this.disponibilidad = disponibilidad;}

}
