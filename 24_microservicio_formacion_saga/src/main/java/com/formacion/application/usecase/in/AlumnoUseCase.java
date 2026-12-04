package com.formacion.application.usecase.in;

import java.util.Optional;

import com.formacion.domain.model.Alumno;

public interface AlumnoUseCase {
	Long alta(Long id, String nombre, String email, boolean habilitado);
	Optional<Alumno> buscar(Long id);
}
