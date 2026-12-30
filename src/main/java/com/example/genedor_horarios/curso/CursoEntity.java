package com.example.genedor_horarios.curso;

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

@Entity(name = "Curso")
public class CursoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "horas_teoricas")
    private Integer horasTeoricas;

    @Column(name = "horas_praticas")
    private Integer horasPracticas;

    @Column(name = "creditos")
    private Integer creditos;

    @Column(name = "tipo_curso")
    private TipoCurso tipoCurso;

    @Column(name = "ciclo")
    private Integer ciclo;

    // RELACIONES CON LAS OTRAS ENTIDADES

    @OneToMany(mappedBy = "curso")
    private List<NrcEntity> nrcs = new ArrayList<>();

    @OneToMany(mappedBy = "curso")
    private List<DocenteCursoEntity> docenteCursos = new ArrayList<>();

    public CursoEntity() {
    }

    public CursoEntity(String codigo, String nombre, Integer horasTeoricas, Integer horasPracticas, Integer creditos,
            TipoCurso tipoCurso, Integer ciclo) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.horasTeoricas = horasTeoricas;
        this.horasPracticas = horasPracticas;
        this.creditos = creditos;
        this.tipoCurso = tipoCurso;
        this.ciclo = ciclo;

    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return this.codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return this.nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getHorasTeoricas() {
        return this.horasTeoricas;
    }

    public void setHorasTeoricas( Integer horasTeoricas){
        this.horasTeoricas = horasTeoricas;
    }

    public Integer getHorasPracticas() {
        return this.horasPracticas;
    }

    public void setHorasPracticas( Integer horasPracticas){
        this.horasPracticas = horasPracticas;
    }

    public Integer getCreditos() {
        return this.creditos;
    }

    public void setCreditos(Integer creditos) {
        this.creditos = creditos;
    }

    public TipoCurso getTipoCurso () {
        return  this.tipoCurso;
    }

    public void setTipoCurso ( TipoCurso tipoCurso) {
        this.tipoCurso = tipoCurso;
    }

    public Integer getCiclo () {
        return  this.ciclo;
    }

    public void setCiclo (Integer ciclo) {
        this.ciclo = ciclo;
    }

    public List<NrcEntity> getNrcs() {
        return this.nrcs;
    }

    public void setNrcs(List<NrcEntity> nrcs) {
        this.nrcs = nrcs;
    }

    public List<DocenteCursoEntity> getDocenteCursoEntity() {
        
        return this.docenteCursos;
    }
    public void setDocenteCurso(List<DocenteCursoEntity> docenteCursoEntities) {
        this.docenteCursos = docenteCursoEntities;
    }
}
