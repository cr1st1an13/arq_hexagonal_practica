package com.formacion.aulas.infraestructure.adapter.in.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.formacion.aulas.application.usecase.AulaUseCase;
import com.formacion.aulas.infraestructure.adapter.in.rest.dtos.AulaDto;
import com.formacion.aulas.infraestructure.adapter.in.rest.mappers.AulaDtoMapper;

/**
 * Adaptador de entrada REST: depende solo del puerto de entrada (AulaUseCase),
 * nunca de la implementación del servicio ni del repositorio.
 */
@RestController
@RequestMapping("/aulas")
public class AulaController {

    private final AulaUseCase aulaUseCase;
    private final AulaDtoMapper aulaDtoMapper;

    public AulaController(AulaUseCase aulaUseCase, AulaDtoMapper aulaDtoMapper) {
        this.aulaUseCase = aulaUseCase;
        this.aulaDtoMapper = aulaDtoMapper;
    }

    /**
     * Reserva un aula libre con al menos la capacidad indicada.
     * POST /aulas/reservas?capacidad=20
     * 200 con el aula reservada, 409 si no hay ninguna disponible.
     */
    @PostMapping("/reservas")
    public ResponseEntity<AulaDto> reservarAula(@RequestParam int capacidad) {
        return aulaUseCase.reservarAulaDisponible(capacidad)
                .map(aulaDtoMapper::toDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.CONFLICT).build());
    }

    /**
     * Anula la reserva de un aula.
     * DELETE /aulas/reserva/{idAula}
     * 204 si se anuló, 404 si el aula no existe o no estaba reservada.
     */
    @DeleteMapping("/reserva/{idAula}")
    public ResponseEntity<Void> anularReserva(@PathVariable int idAula) {
        return aulaUseCase.anularReserva(idAula)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
