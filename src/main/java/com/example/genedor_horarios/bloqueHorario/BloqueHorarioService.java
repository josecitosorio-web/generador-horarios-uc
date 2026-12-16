package com.example.genedor_horarios.bloqueHorario;

import java.time.LocalTime;
import java.util.List;
import java.util.Map;


import com.example.genedor_horarios.docente.DocenteEntity;

public interface BloqueHorarioService {

    List<BloqueHorario> listarTodos();
    void registrarBloque(Long id, DiaSemana dia, LocalTime horaInicio, LocalTime horaFin, String aulaCodigo, String nrcCodigo);
    BloqueHorario encontrarPorId (Long id);
    void eliminarPorId(Long id);
    Map<String,String> mostrarHorario (String nrc);
    Long cantidadBloque ();
    List<BloqueHorarioEntity> obtenerTodosLosBloquesPorNrc(String nrc);
    Boolean BloqueEstaDentroDisponibilidadDocente (DocenteEntity docente, BloqueHorarioEntity bloquePropuesta);
}
