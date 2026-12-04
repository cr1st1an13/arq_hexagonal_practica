package com.formacion.aulas.infraestructure.adapter.in.rest.mappers;

import org.springframework.stereotype.Component;

import com.formacion.aulas.domain.model.Aula;
import com.formacion.aulas.infraestructure.adapter.in.rest.dtos.AulaDto;

/**
 * Traduce entre el modelo de dominio y el DTO expuesto por la API REST.
 */
@Component
public class AulaDtoMapper {

    public AulaDto toDto(Aula aula) {
        if (aula == null) {
            return null;
        }
        return new AulaDto(aula.getIdAula(), aula.getCapacidad(), aula.isOcupada());
    }

    public Aula toDomain(AulaDto dto) {
        if (dto == null) {
            return null;
        }
        return new Aula(dto.idAula(), dto.capacidad(), dto.ocupada());
    }
}
