package com.example.genedor_horarios.docente;

import java.util.ArrayList;
import java.util.List;

import com.example.genedor_horarios.docenteCurso.DocenteCursoEntity;
import com.example.genedor_horarios.nrc.NrcEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity(name = "DOCENTE")
public class DocenteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_docente")
    private String nombreDocente;

    @Column(name = "horas_lectivas")
    private Integer horasLectivas;

    @Column(name = "disponibilidad")
    private DisponibilidadDocente disponibilidad;

    // RELACIONES CON LAS OTRAS ENTIDADES

    @OneToMany(mappedBy = "docente")
    private List<DocenteCursoEntity> docenteCursos = new ArrayList<>();

    @OneToMany(mappedBy = "docente")
    private List<NrcEntity> nrcs = new ArrayList<>();

    public DocenteEntity () {}

    public DocenteEntity (String nombreDocente, Integer horasLectivas,  DisponibilidadDocente disponibilidad) {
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
