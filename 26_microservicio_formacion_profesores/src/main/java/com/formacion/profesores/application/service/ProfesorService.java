package com.formacion.profesores.application.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.formacion.profesores.application.usecase.ProfesorUseCase;
import com.formacion.profesores.domain.model.Profesor;
import com.formacion.profesores.domain.repository.ProfesorRepository;

@Service
public class ProfesorService implements ProfesorUseCase {
    private final ProfesorRepository profesorRepository;

    public ProfesorService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    @Override
    public Optional<Profesor> buscarProfesorPorDni(String dni) {
        return profesorRepository.buscarPorDni(dni);
    }

    @Override
    public void guardarProfesor(Profesor profesor) {
        profesorRepository.guardar(profesor);
    }

    @Override
    public Optional<Profesor> reservarProfesorDisponible(String tematica) {
        return profesorRepository.reservarProfesorDisponible(tematica);
    }

    @Override
    public boolean anularReserva(String dni) {
        return profesorRepository.anularReserva(dni);
    }
}
