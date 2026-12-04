package com.formacion.application.usecase.in;

import java.util.Optional;

import com.formacion.domain.model.Curso;

public interface CursoUseCase {
	Long alta(Curso curso);
	Optional<Curso> buscar(Long id);
}
