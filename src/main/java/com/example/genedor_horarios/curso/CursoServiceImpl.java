package com.example.genedor_horarios.curso;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.genedor_horarios.bloqueHorario.BloqueHorarioEntity;

@Service
public class CursoServiceImpl implements CursoService {

    private final CursoRepository cursoRepository;

    public CursoServiceImpl(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    @Override
    public List<Curso> listarTodos() {

        return CursoAdapter.toModelList(cursoRepository.findAll());

    }

    @Override
    public void agregarCurso(Curso curso) {

        cursoRepository.save(CursoAdapter.toEntity(curso));

    }

    @Override
    public Curso buscarPorId(Long id) {

        return CursoAdapter.toModel(cursoRepository.findById(id).orElse(null));

    }

    @Override
    public void eliminarPorId(Long id) {

        cursoRepository.deleteById(id);

    }

    @Override
    public Long cantidadCurso() {

        return cursoRepository.count();

    }

    @Override
    public boolean programacionHorasSyllabus(CursoEntity curso, List<BloqueHorarioEntity> bloquesCandidatos) {

        boolean resultado = false;
        double horasCandidataTeorico = 0;
        double horasCandidataPractico = 0;
        double cantidadHorasTeoricoCurso = curso.getHorasTeoricas();
        double cantidadHorasPracticaCurso = curso.getHorasPracticas();

        for (BloqueHorarioEntity bloqueCandidato : bloquesCandidatos) {

            if (bloqueCandidato.getNrc().getEsPrincipal()) {
                horasCandidataTeorico++;
            } else {
                horasCandidataPractico++;
            }

        }

        if (cantidadHorasTeoricoCurso == horasCandidataTeorico * 2 && cantidadHorasPracticaCurso == horasCandidataPractico * 2) {
            resultado = true;
            
        }

        return resultado;

    }
}
