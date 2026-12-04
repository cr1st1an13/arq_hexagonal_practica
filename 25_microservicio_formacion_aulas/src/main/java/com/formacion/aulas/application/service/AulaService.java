package com.formacion.aulas.application.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.formacion.aulas.application.usecase.AulaUseCase;
import com.formacion.aulas.domain.model.Aula;
import com.formacion.aulas.domain.repository.AulaRepository;

@Service
public class AulaService implements AulaUseCase {
    private final AulaRepository aulaRepository;

    public AulaService(AulaRepository aulaRepository) {
        this.aulaRepository = aulaRepository;
    }

    @Override
    public Optional<Aula> buscarAulaPorId(int idAula) {
        return aulaRepository.buscarPorId(idAula);
    }

    @Override
    public void guardarAula(Aula aula) {
        aulaRepository.guardar(aula);
    }

    @Override
    public Optional<Aula> reservarAulaDisponible(int capacidad) {
        return aulaRepository.reservarAulaDisponible(capacidad);
    }

    @Override
    public boolean anularReserva(int idAula) {
        return aulaRepository.anularReserva(idAula);
    }
}
