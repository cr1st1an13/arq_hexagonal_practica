package com.formacion.profesores.domain.repository;

import java.util.Optional;

import com.formacion.profesores.domain.model.Profesor;

public interface ProfesorRepository {
    Optional<Profesor> buscarPorDni(String dni);
    void guardar(Profesor profesor);
    Optional<Profesor> reservarProfesorDisponible(String tematica);
    boolean anularReserva(String dni);
}
