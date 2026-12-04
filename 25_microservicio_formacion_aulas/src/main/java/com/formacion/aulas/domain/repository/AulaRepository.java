package com.formacion.aulas.domain.repository;

import java.util.Optional;

import com.formacion.aulas.domain.model.Aula;

public interface AulaRepository {
    Optional<Aula> buscarPorId(int idAula);
    void guardar(Aula aula);
    Optional<Aula> reservarAulaDisponible(int capacidad);
    boolean anularReserva(int idAula);
}
