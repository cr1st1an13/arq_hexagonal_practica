package com.formacion.domain.service;

import com.formacion.domain.model.Alumno;
import com.formacion.domain.model.Curso;
import com.formacion.domain.model.Matricula;
import com.formacion.domain.repository.MatriculaRepository;

public class MatriculacionService {

    private final MatriculaRepository matriculaRepository;

    public MatriculacionService(MatriculaRepository matriculaRepository) {

        this.matriculaRepository = matriculaRepository;
    }

    public void validarYReservar(Alumno alumno,Curso curso) {

        if (!alumno.estaHabilitado()) {
            throw new IllegalStateException(
                "El alumno no está habilitado"
            );
        }

        boolean yaMatriculado =
            matriculaRepository.existeMatriculaActiva(alumno.getId(),curso.getId());

        if (yaMatriculado) {
            throw new IllegalStateException(
                "El alumno ya tiene una matrícula activa en este curso"
            );
        }

        curso.reservarPlaza();
    }

    public void cancelar(Matricula matricula,Curso curso) {

        boolean liberarPlaza = matricula.cancelar();

        if (liberarPlaza) {
            curso.liberarPlaza();
        }
    }
}
