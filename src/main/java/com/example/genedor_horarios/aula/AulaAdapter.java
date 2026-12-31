package com.example.genedor_horarios.aula;

import java.util.List;
import java.util.stream.Collectors;

public class AulaAdapter {
    
    public static Aula toModel (AulaEntity entity) {
        if(entity == null) return  null;

        Aula model = new Aula();
        model.setId(entity.getId());
        model.setCodigo(entity.getCodigo());
        model.setTipoAula(entity.getTipoAula());

        return model;

    }

    public static AulaEntity toEntity (Aula model) {
        if(model == null) return  null;

        AulaEntity entity = new AulaEntity();
        entity.setId(model.getId());
        entity.setCodigo(model.getCodigo());
        entity.setTipoAula(model.getTipoAula());

        return entity;
    }

    public static List<Aula> toModeList(List<AulaEntity> entities) {

        return entities.stream()
                .map(AulaAdapter::toModel)
                .collect(Collectors.toList());
    }

}
