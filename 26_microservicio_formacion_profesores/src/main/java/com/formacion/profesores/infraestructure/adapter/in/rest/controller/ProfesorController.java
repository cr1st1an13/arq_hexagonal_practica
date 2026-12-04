package com.formacion.profesores.infraestructure.adapter.in.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.formacion.profesores.application.usecase.ProfesorUseCase;
import com.formacion.profesores.infraestructure.adapter.in.rest.dtos.ProfesorDto;
import com.formacion.profesores.infraestructure.adapter.in.rest.mappers.ProfesorDtoMapper;

/**
 * Adaptador de entrada REST: depende solo del puerto de entrada (ProfesorUseCase),
 * nunca de la implementación del servicio ni del repositorio.
 */
@CrossOrigin("*")
@RestController
@RequestMapping("/profesores")
public class ProfesorController {

    private final ProfesorUseCase profesorUseCase;
    private final ProfesorDtoMapper profesorDtoMapper;

    public ProfesorController(ProfesorUseCase profesorUseCase, ProfesorDtoMapper profesorDtoMapper) {
        this.profesorUseCase = profesorUseCase;
        this.profesorDtoMapper = profesorDtoMapper;
    }

    /**
     * Reserva un profesor disponible cuya temática contenga el texto indicado.
     * POST /profesores/reservas?tematica=java
     * 200 con el profesor reservado, 409 si no hay ninguno disponible,
     * 400 si la temática llega vacía (coincidiría con cualquier profesor).
     */
    @PostMapping("/reservas")
    public ResponseEntity<ProfesorDto> reservarProfesor(@RequestParam String tematica) {
        if (tematica.isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return profesorUseCase.reservarProfesorDisponible(tematica.trim())
                .map(profesorDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.CONFLICT).build());
    }

    /**
     * Anula la reserva de un profesor y lo deja disponible de nuevo.
     * DELETE /profesores/reserva/{dni}
     * 204 si se anuló, 404 si el profesor no existe o no estaba reservado.
     */
    @DeleteMapping("/reserva/{dni}")
    public ResponseEntity<Void> anularReserva(@PathVariable String dni) {
        return profesorUseCase.anularReserva(dni)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
