package com.example.genedor_horarios.aula;

import java.util.ArrayList;
import java.util.List;

import com.example.genedor_horarios.bloqueHorario.BloqueHorarioEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity(name = "Aula")
public class AulaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo")
    private String codigo;

    @Column(name = "tipo_aula")
    private TipoAula tipoAula;

    // RELACIONES CON LAS OTRAS ENTIDADES
    @OneToMany(mappedBy = "tipoAula")
    private List<BloqueHorarioEntity> bloquesHorarios = new ArrayList<>();

    public AulaEntity () {}

    public AulaEntity (String codigo,TipoAula tipoAula) {

        this.codigo = codigo;
        this.tipoAula= tipoAula;

    }

    public Long getId () {return this.id;}
    public void setId (Long id) {this.id = id;}

    public String getCodigo () {return  this.codigo;}
    public void setCodigo (String codigo) {this.codigo = codigo;}

    public TipoAula getTipoAula () {return  this.tipoAula;}
    public void setTipoAula (TipoAula tipoAula) {this.tipoAula = tipoAula;}

    public List<BloqueHorarioEntity> getHorarioEntities () {return this.bloquesHorarios;}
    public void setHorarioEntities (List<BloqueHorarioEntity> horarioEntities) {this.bloquesHorarios = horarioEntities;}
    
}
