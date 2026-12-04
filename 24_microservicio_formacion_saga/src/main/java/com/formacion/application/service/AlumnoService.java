package com.formacion.application.service;

import java.util.Optional;

import com.formacion.application.usecase.in.AlumnoUseCase;
import com.formacion.domain.model.Alumno;
import com.formacion.domain.model.Email;
import com.formacion.domain.repository.AlumnoRepository;

public class AlumnoService implements AlumnoUseCase {

    private final AlumnoRepository alumnoRepository;

    public AlumnoService(AlumnoRepository alumnoRepository) {
        this.alumnoRepository = alumnoRepository;
    }

    @Override
    public Long alta(Long id, String nombre, String email, boolean habilitado) {

     

        if (alumnoRepository.buscarPorId(id)!=null) {
            throw new IllegalArgumentException(
                    "Ya existe un alumno con ese id");
        }

        Alumno alumno = new Alumno(id,nombre, new Email(email),habilitado);

        alumnoRepository.guardar(alumno);

        return alumno.getId();
    }
    @Override
    public Optional<Alumno> buscar(Long id) {
        return Optional.of(alumnoRepository.buscarPorId(id));
    }
}
