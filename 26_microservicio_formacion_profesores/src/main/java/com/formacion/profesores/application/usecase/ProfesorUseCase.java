package com.formacion.profesores.application.usecase;

import java.util.Optional;

import com.formacion.profesores.domain.model.Profesor;

public interface ProfesorUseCase {
    Optional<Profesor> buscarProfesorPorDni(String dni);
    void guardarProfesor(Profesor profesor);
    Optional<Profesor> reservarProfesorDisponible(String tematica);
    boolean anularReserva(String dni);
}
