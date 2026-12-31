package com.example.genedor_horarios.docenteCurso;

import java.util.List;
import java.util.stream.Collectors;

import com.example.genedor_horarios.curso.CursoAdapter;
import com.example.genedor_horarios.docente.DocenteAdapter;

public class DocenteCursoAdapter {
    
    public static DocenteCurso toModel (DocenteCursoEntity entity){
        if(entity == null) return  null;

        DocenteCurso model = new DocenteCurso();
        model.setCurso(CursoAdapter.toModel(entity.getCurso()));
        model.setDocente(DocenteAdapter.toModel(entity.getDocente()));

        return  model;
    }

    public static DocenteCursoEntity toEntity (DocenteCurso model) {
        if(model == null) return  null;

        DocenteCursoEntity entity = new DocenteCursoEntity();
        entity.setCurso(CursoAdapter.toEntity(model.getCurso()));
        entity.setDocente(DocenteAdapter.toEntity(model.getDocente()));

        return entity;
    }

    public static  List<DocenteCurso> toModelList(List<DocenteCursoEntity> entities) {
        
        return entities.stream()
                .map(DocenteCursoAdapter::toModel)
                .collect(Collectors.toList());
    }
}
