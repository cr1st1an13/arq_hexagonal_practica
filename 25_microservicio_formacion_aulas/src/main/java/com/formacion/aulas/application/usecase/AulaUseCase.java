package com.formacion.aulas.application.usecase;

import java.util.Optional;

import com.formacion.aulas.domain.model.Aula;

public interface AulaUseCase {
    Optional<Aula> buscarAulaPorId(int idAula);
    void guardarAula(Aula aula);
    Optional<Aula> reservarAulaDisponible(int capacidad);
    boolean anularReserva(int idAula);
}
