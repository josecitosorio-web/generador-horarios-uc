package com.example.genedor_horarios.aulaAmbiente;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AulaAmbienteRepository extends  JpaRepository<AulaAmbienteEntity, Long>{

    AulaAmbienteEntity findByCodigo (String codigo);
    
}
