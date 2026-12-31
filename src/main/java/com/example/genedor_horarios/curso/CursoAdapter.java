package com.example.genedor_horarios.curso;

import java.util.List;
import java.util.stream.Collectors;

public class CursoAdapter {
    
    public static Curso toModel (CursoEntity entity) {
        if(entity == null) return null;

        Curso model = new Curso();
        model.setId(entity.getId());
        model.setCodigo(entity.getCodigo());
        model.setNombre(entity.getNombre());
        model.setHorasTeoricas(entity.getHorasTeoricas());
        model.setHorasPracticas(entity.getHorasPracticas());
        model.setCreditos(entity.getCreditos());
        model.setTipoCurso(entity.getTipoCurso());
        model.setCiclo(entity.getCiclo());

        return model;
    }

    public static CursoEntity toEntity (Curso model) {
        if(model == null) return null;

        CursoEntity entity = new CursoEntity();
        entity.setId(model.getId());
        entity.setCodigo(model.getCodigo());
        entity.setNombre(model.getNombre());
        entity.setHorasTeoricas(model.getHorasTeoricas());
        entity.setHorasPracticas(model.getHorasPracticas());
        entity.setCreditos(model.getCreditos());
        entity.setTipoCurso(model.getTipoCurso());
        entity.setCiclo(model.getCiclo());

        return entity;
    }

    public static List<Curso> toModelList(List<CursoEntity> entities){

        return entities.stream()
                .map(CursoAdapter::toModel)
                .collect(Collectors.toList());

    }

}
