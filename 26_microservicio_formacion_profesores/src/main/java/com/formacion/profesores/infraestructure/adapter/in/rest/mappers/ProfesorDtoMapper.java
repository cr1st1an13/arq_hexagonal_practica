package com.formacion.profesores.infraestructure.adapter.in.rest.mappers;

import org.springframework.stereotype.Component;

import com.formacion.profesores.domain.model.Profesor;
import com.formacion.profesores.infraestructure.adapter.in.rest.dtos.ProfesorDto;

/**
 * Traduce entre el modelo de dominio y el DTO expuesto por la API REST.
 */
@Component
public class ProfesorDtoMapper {

    public ProfesorDto toDto(Profesor profesor) {
        if (profesor == null) {
            return null;
        }
        return new ProfesorDto(profesor.getDni(), profesor.getNombre(),
                profesor.isDisponible(), profesor.getTematica());
    }

    public Profesor toDomain(ProfesorDto dto) {
        if (dto == null) {
            return null;
        }
        return new Profesor(dto.dni(), dto.nombre(), dto.disponible(), dto.tematica());
    }
}
