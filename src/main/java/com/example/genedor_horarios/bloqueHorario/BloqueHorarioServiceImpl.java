package com.example.genedor_horarios.bloqueHorario;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.genedor_horarios.aulaAmbiente.AulaAmbiente;
import com.example.genedor_horarios.aulaAmbiente.AulaAmbienteAdapter;
import com.example.genedor_horarios.aulaAmbiente.AulaAmbienteRepository;
import com.example.genedor_horarios.docente.DocenteEntity;
import com.example.genedor_horarios.docente.Turno;
import com.example.genedor_horarios.nrc.Nrc;
import com.example.genedor_horarios.nrc.NrcAdapter;
import com.example.genedor_horarios.nrc.NrcEntity;
import com.example.genedor_horarios.nrc.NrcRepository;

@Service
public class BloqueHorarioServiceImpl implements BloqueHorarioService {

    private final BloqueHorarioRepository bloqueHorarioRepository;
    private final NrcRepository nrcRepository;
    private final AulaAmbienteRepository aulaAmbienteRepository;

    public BloqueHorarioServiceImpl(BloqueHorarioRepository bloqueHorarioRepository, NrcRepository nrcRepository,
            AulaAmbienteRepository aulaAmbienteRepository) {

        this.bloqueHorarioRepository = bloqueHorarioRepository;
        this.nrcRepository = nrcRepository;
        this.aulaAmbienteRepository = aulaAmbienteRepository;
    }

    @Override
    public List<BloqueHorario> listarTodos() {

        return BloqueHorarioAdapter.toModelList(bloqueHorarioRepository.findAll());

    }

    @Override
    public void registrarBloque(Long id, DiaSemana dia, LocalTime horaInicio, LocalTime horaFin, String aulaCodigo,
            String nrcCodigo) {

        // Nrc nrc = nrcService.buscarPorCodigo(nrcCodigo);
        Nrc nrc = NrcAdapter.toModel(nrcRepository.findByCodigo(nrcCodigo));
        AulaAmbiente aula = AulaAmbienteAdapter.toModel(aulaAmbienteRepository.findByCodigo(aulaCodigo));

        BloqueHorario bloqueNuevo = new BloqueHorario(id, dia, horaInicio, horaFin, aula, nrc);

        bloqueHorarioRepository.save(BloqueHorarioAdapter.toEntity(bloqueNuevo));

    }

    @Override
    public BloqueHorario encontrarPorId(Long id) {

        return BloqueHorarioAdapter.toModel(bloqueHorarioRepository.findById(id).orElse(null));

    }

    @Override
    public void eliminarPorId(Long id) {

        bloqueHorarioRepository.deleteById(id);

    }

    @Override
    public Map<String, String> mostrarHorario(String nrc) {

        Map<String, String> horarioMap = new HashMap<>();

        List<BloqueHorarioEntity> bloqueHorarios = obtenerTodosLosBloquesPorNrc(nrc);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");

        for (BloqueHorarioEntity bloque : bloqueHorarios) {

            String horaInicioFormateado = bloque.getHoraInicio().format(formato);

            String clave = bloque.getDia().toString() + "-" + horaInicioFormateado;

            horarioMap.put(clave, bloque.getNrc().getCurso().getNombre());

        }

        return horarioMap;
    }

    @Override
    public Long cantidadBloque() {

        return bloqueHorarioRepository.count();

    }

    @Override
    public List<BloqueHorarioEntity> obtenerTodosLosBloquesPorNrc(String nrc) {

        NrcEntity nrcEncontrado = nrcRepository.findByCodigo(nrc);

        if (nrcEncontrado.getNrcVinculado() != null) {

            List<BloqueHorarioEntity> bloquesPrincipales = bloqueHorarioRepository.findByNrcCodigo(nrc);
            List<BloqueHorarioEntity> bloquesLigados = bloqueHorarioRepository
                    .findByNrcCodigo(nrcEncontrado.getNrcVinculado().getCodigo());

            bloquesPrincipales.addAll(bloquesLigados);

            return bloquesPrincipales;
        }

        return bloqueHorarioRepository.findByNrcCodigo(nrc);

    }

    @Override
    public Boolean BloqueEstaDentroDisponibilidadDocente(DocenteEntity docente, BloqueHorarioEntity bloquePropuesta) {

        Set<Turno> turno = docente.getDisponibilidad();
        LocalTime horaInicio = null;
        LocalTime horaFin = null;

        // asignación de las horas en base al turno del docente

        if (turno.contains(Turno.MANANA)) {
            horaInicio = LocalTime.of(7, 0);
            horaFin = LocalTime.of(13, 30);
        }

        if (turno.contains(Turno.TARDE)) {
            horaInicio = LocalTime.of(14, 0);
            horaFin = LocalTime.of(18, 50);
        }

        if (turno.contains(Turno.NOCHE)) {
            horaInicio = LocalTime.of(19, 0);
            horaFin = LocalTime.of(22, 30);
        }

        // validacion si el bloque esta dentro de los rango

        boolean inicioValido = bloquePropuesta.getHoraInicio().isAfter(horaInicio) || bloquePropuesta.getHoraInicio().equals(horaInicio);
        boolean finValido = bloquePropuesta.getHoraFin().isBefore(horaFin) || bloquePropuesta.getHoraFin().equals(horaFin);

        return inicioValido && finValido;
    }

}
