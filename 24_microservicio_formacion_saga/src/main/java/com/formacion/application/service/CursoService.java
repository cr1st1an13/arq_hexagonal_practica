package com.formacion.application.service;

import java.util.Optional;

import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.domain.model.Curso;
import com.formacion.domain.repository.CursoRepository;

import io.micrometer.observation.annotation.Observed;

public class CursoService implements CursoUseCase {
	CursoRepository cursoRepository;
	
	public CursoService(CursoRepository cursoRepository) {
		super();
		this.cursoRepository = cursoRepository;
	}

	@Override
	public Long alta(Curso curso) {
		if (cursoRepository.buscarPorId(curso.getId())!=null) {
            throw new IllegalArgumentException(
                    "Ya existe un curso con ese id");
        }

        cursoRepository.guardar(curso);

        return curso.getId();
	}
	@Observed(name = "cursos.buscar")
	@Override
	public Optional<Curso> buscar(Long id) {
		return Optional.of(cursoRepository.buscarPorId(id));
	}

}
