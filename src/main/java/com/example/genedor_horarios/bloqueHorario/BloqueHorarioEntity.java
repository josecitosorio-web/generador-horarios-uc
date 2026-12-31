package com.example.genedor_horarios.bloqueHorario;

import java.time.LocalTime;

import com.example.genedor_horarios.aula.AulaEntity;
import com.example.genedor_horarios.nrc.NrcEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity(name = "BloqueHorario")
public class BloqueHorarioEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "dia")
    private DiaSemana dia;

    @Column(name = "hora_inicio")
    private LocalTime horaInicio;

    @Column(name = "hora_fin")
    private LocalTime horaFin;

    @Column(name = "tipo_sesion")
    private TipoSesion tipoSesion;

    // RELACIONES CON LAS OTRAS ENTIDADES

    @ManyToOne
    @JoinColumn(name = "nrc_id")
    private NrcEntity nrc;

    @ManyToOne
    @JoinColumn(name = "aula_id")
    private AulaEntity aula;

    public BloqueHorarioEntity () {}

    public BloqueHorarioEntity (DiaSemana dia, LocalTime horaInicio, LocalTime horaFin, TipoSesion tipoSesion) {

        this.dia = dia;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.tipoSesion = tipoSesion;
        
    }

    public Long getId () {return this.id;}
    public void setId (Long id) {this.id = id;}

    public DiaSemana getDia () { return this.dia;}
    public void setDia (DiaSemana dia) {this.dia = dia;}

    public LocalTime getHoraInicio () {return this.horaInicio;}
    public void setHoraInicio (LocalTime horaInicio) {this.horaInicio = horaInicio;} 

    public LocalTime getHoraFin () {return this.horaFin;}
    public void setHoraFin (LocalTime horaFin) {this.horaFin = horaFin;}

    public TipoSesion getTipoSesion () {return this.tipoSesion;}
    public void setTipoSesion (TipoSesion tipoSesion) {this.tipoSesion = tipoSesion;}

    public NrcEntity getNrc () { return this.nrc;}
    public void setNrc (NrcEntity nrc) { this.nrc = nrc;}

    public AulaEntity getAula () {return this.aula;}
    public void setAula (AulaEntity aula) {this.aula = aula;}

}
