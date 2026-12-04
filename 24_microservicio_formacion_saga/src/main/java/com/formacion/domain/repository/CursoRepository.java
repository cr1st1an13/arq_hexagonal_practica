package com.formacion.domain.repository;

import com.formacion.domain.model.Curso;

public interface CursoRepository {
	Curso buscarPorId(Long id);
	void guardar(Curso curso);
}
